package com.inventoryku;

import org.json.JSONObject;
import okhttp3.ResponseBody;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.inventoryku.api.ApiService;
import com.inventoryku.api.RetrofitClient;
import com.inventoryku.session.SessionManager;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginActivity extends AppCompatActivity {

    EditText etUsername, etPassword;
    Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> {

            String username = etUsername.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            // Validasi kosong
            if (username.isEmpty()) {
                etUsername.setError("Username tidak boleh kosong");
                etUsername.requestFocus();
                return;
            }

            if (password.isEmpty()) {
                etPassword.setError("Password tidak boleh kosong");
                etPassword.requestFocus();
                return;
            }

            ApiService api = RetrofitClient
                    .getClient()
                    .create(ApiService.class);

            api.login(username, password).enqueue(new Callback<ResponseBody>() {

                @Override
                public void onResponse(Call<ResponseBody> call,
                                       Response<ResponseBody> response) {

                    if (response.isSuccessful() && response.body() != null) {

                        try {

                            String hasil = response.body().string();

                            JSONObject json = new JSONObject(hasil);

                            boolean status = json.getBoolean("status");

                            if (status) {

                                SessionManager session =
                                        new SessionManager(LoginActivity.this);

                                session.setLogin(true);

                                Toast.makeText(
                                        LoginActivity.this,
                                        "Login berhasil",
                                        Toast.LENGTH_SHORT
                                ).show();

                                startActivity(new Intent(
                                        LoginActivity.this,
                                        MainActivity.class));

                                finish();

                            } else {

                                Toast.makeText(
                                        LoginActivity.this,
                                        json.getString("message"),
                                        Toast.LENGTH_SHORT
                                ).show();

                            }

                        } catch (Exception e) {

                            e.printStackTrace();

                            Toast.makeText(
                                    LoginActivity.this,
                                    "Terjadi kesalahan",
                                    Toast.LENGTH_SHORT
                            ).show();

                        }

                    }

                }

                @Override
                public void onFailure(Call<ResponseBody> call,
                                      Throwable t) {

                    Toast.makeText(
                            LoginActivity.this,
                            "Tidak dapat terhubung ke server",
                            Toast.LENGTH_LONG
                    ).show();

                }

            });

        });

    }
}