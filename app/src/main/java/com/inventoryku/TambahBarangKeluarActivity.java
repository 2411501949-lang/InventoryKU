package com.inventoryku;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.inventoryku.api.ApiService;
import com.inventoryku.api.RetrofitClient;
import com.inventoryku.model.Barang;

import java.util.ArrayList;
import java.util.List;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TambahBarangKeluarActivity extends AppCompatActivity {

    Spinner spBarang;
    EditText etTanggal, etJumlah;
    Button btnSimpan;

    List<Barang> listBarang = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tambah_barang_keluar);

        spBarang = findViewById(R.id.spBarang);
        etTanggal = findViewById(R.id.etTanggal);
        etJumlah = findViewById(R.id.etJumlah);
        btnSimpan = findViewById(R.id.btnSimpan);

        loadBarang();

        btnSimpan.setOnClickListener(v -> simpanData());
    }

    private void loadBarang() {

        ApiService api = RetrofitClient.getClient().create(ApiService.class);

        api.getBarang().enqueue(new Callback<List<Barang>>() {

            @Override
            public void onResponse(Call<List<Barang>> call, Response<List<Barang>> response) {

                if (response.isSuccessful() && response.body() != null) {

                    listBarang = response.body();

                    List<String> namaBarang = new ArrayList<>();

                    for (Barang barang : listBarang) {
                        namaBarang.add(barang.getNamaBarang());
                    }

                    ArrayAdapter<String> adapter = new ArrayAdapter<>(
                            TambahBarangKeluarActivity.this,
                            android.R.layout.simple_spinner_dropdown_item,
                            namaBarang
                    );

                    spBarang.setAdapter(adapter);

                }

            }

            @Override
            public void onFailure(Call<List<Barang>> call, Throwable t) {

                Toast.makeText(
                        TambahBarangKeluarActivity.this,
                        t.getMessage(),
                        Toast.LENGTH_SHORT
                ).show();

            }

        });

    }

    private void simpanData() {

        if (listBarang.isEmpty()) {

            Toast.makeText(this,
                    "Data barang kosong",
                    Toast.LENGTH_SHORT).show();

            return;
        }

        Barang barang = listBarang.get(spBarang.getSelectedItemPosition());

        ApiService api = RetrofitClient.getClient().create(ApiService.class);

        api.tambahBarangKeluar(
                String.valueOf(barang.getId()),
                etTanggal.getText().toString(),
                etJumlah.getText().toString()
        ).enqueue(new Callback<ResponseBody>() {

            @Override
            public void onResponse(Call<ResponseBody> call,
                                   Response<ResponseBody> response) {

                if (response.isSuccessful()) {

                    Toast.makeText(
                            TambahBarangKeluarActivity.this,
                            "Transaksi berhasil",
                            Toast.LENGTH_SHORT
                    ).show();

                    finish();

                } else {

                    Toast.makeText(
                            TambahBarangKeluarActivity.this,
                            "Gagal menyimpan",
                            Toast.LENGTH_SHORT
                    ).show();

                }

            }

            @Override
            public void onFailure(Call<ResponseBody> call,
                                  Throwable t) {

                Toast.makeText(
                        TambahBarangKeluarActivity.this,
                        t.getMessage(),
                        Toast.LENGTH_LONG
                ).show();

            }

        });

    }

}