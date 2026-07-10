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

public class TambahBarangActivity extends AppCompatActivity {

    EditText etKode, etNama, etKategori, etStok, etSatuan;
    Button btnSimpan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tambah_barang);

        etKode = findViewById(R.id.etKode);
        etNama = findViewById(R.id.etNama);
        etKategori = findViewById(R.id.etKategori);
        etStok = findViewById(R.id.etStok);
        etSatuan = findViewById(R.id.etSatuan);
        btnSimpan = findViewById(R.id.btnSimpan);

        btnSimpan.setOnClickListener(v -> simpanBarang());
    }

    private void simpanBarang() {

        ApiService api = RetrofitClient.getClient().create(ApiService.class);

        Call<ResponseBody> call = api.tambahBarang(
                etKode.getText().toString(),
                etNama.getText().toString(),
                etKategori.getText().toString(),
                etStok.getText().toString(),
                etSatuan.getText().toString()
        );

        call.enqueue(new Callback<ResponseBody>() {

            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {

                Toast.makeText(TambahBarangActivity.this,
                        "Data berhasil disimpan",
                        Toast.LENGTH_SHORT).show();

                finish();
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {

                Toast.makeText(TambahBarangActivity.this,
                        t.getMessage(),
                        Toast.LENGTH_LONG).show();

            }
        });

    }

}