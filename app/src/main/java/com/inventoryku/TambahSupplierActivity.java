package com.inventoryku;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.inventoryku.api.ApiService;
import com.inventoryku.api.RetrofitClient;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TambahSupplierActivity extends AppCompatActivity {

    EditText etNama, etAlamat, etTelepon;
    Button btnSimpan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tambah_supplier);

        etNama = findViewById(R.id.etNamaSupplier);
        etAlamat = findViewById(R.id.etAlamatSupplier);
        etTelepon = findViewById(R.id.etTeleponSupplier);

        btnSimpan = findViewById(R.id.btnSimpanSupplier);

        btnSimpan.setOnClickListener(v -> simpanSupplier());

    }

    private void simpanSupplier(){

        String nama = etNama.getText().toString().trim();
        String alamat = etAlamat.getText().toString().trim();
        String telepon = etTelepon.getText().toString().trim();

        if(nama.isEmpty()){
            etNama.setError("Nama Supplier wajib diisi");
            return;
        }

        ApiService api = RetrofitClient
                .getClient()
                .create(ApiService.class);

        api.tambahSupplier(
                nama,
                alamat,
                telepon
        ).enqueue(new Callback<ResponseBody>() {

            @Override
            public void onResponse(Call<ResponseBody> call,
                                   Response<ResponseBody> response) {

                Toast.makeText(
                        TambahSupplierActivity.this,
                        "Supplier berhasil ditambahkan",
                        Toast.LENGTH_SHORT
                ).show();

                finish();

            }

            @Override
            public void onFailure(Call<ResponseBody> call,
                                  Throwable t) {

                Toast.makeText(
                        TambahSupplierActivity.this,
                        t.getMessage(),
                        Toast.LENGTH_LONG
                ).show();

            }

        });

    }

}