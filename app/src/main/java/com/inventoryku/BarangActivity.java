package com.inventoryku;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.inventoryku.adapter.BarangAdapter;
import com.inventoryku.api.ApiService;
import com.inventoryku.api.RetrofitClient;
import com.inventoryku.model.Barang;

import java.util.List;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class BarangActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    FloatingActionButton fabTambah;
    BarangAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_barang);

        recyclerView = findViewById(R.id.recyclerBarang);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        fabTambah = findViewById(R.id.fabTambah);

        fabTambah.setOnClickListener(v -> {

            startActivity(new Intent(
                    BarangActivity.this,
                    TambahBarangActivity.class));

        });

        loadBarang();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadBarang();
    }

    private void loadBarang() {

        ApiService apiService = RetrofitClient
                .getClient()
                .create(ApiService.class);

        apiService.getBarang().enqueue(new Callback<List<Barang>>() {
            @Override
            public void onResponse(Call<List<Barang>> call, Response<List<Barang>> response) {

                if (response.isSuccessful() && response.body() != null) {

                    adapter = new BarangAdapter(response.body(), new BarangAdapter.OnBarangClick() {

                        @Override
                        public void onEdit(Barang barang) {
                            showEditDialog(barang);
                        }

                        @Override
                        public void onDelete(Barang barang) {
                            confirmDelete(barang);
                        }
                    });

                    recyclerView.setAdapter(adapter);
                }
            }

            @Override
            public void onFailure(Call<List<Barang>> call, Throwable t) {

                Toast.makeText(
                        BarangActivity.this,
                        "Gagal mengambil data : " + t.getMessage(),
                        Toast.LENGTH_LONG
                ).show();

            }
        });

    }

    private void confirmDelete(Barang barang) {

        new AlertDialog.Builder(this)
                .setTitle("Konfirmasi")
                .setMessage("Yakin ingin menghapus " + barang.getNamaBarang() + "?")
                .setPositiveButton("Ya", (dialog, which) -> {

                    ApiService api = RetrofitClient
                            .getClient()
                            .create(ApiService.class);

                    api.hapusBarang(String.valueOf(barang.getId()))
                            .enqueue(new Callback<ResponseBody>() {

                                @Override
                                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {

                                    Toast.makeText(
                                            BarangActivity.this,
                                            "Data berhasil dihapus",
                                            Toast.LENGTH_SHORT
                                    ).show();

                                    loadBarang();

                                }

                                @Override
                                public void onFailure(Call<ResponseBody> call, Throwable t) {

                                    Toast.makeText(
                                            BarangActivity.this,
                                            t.getMessage(),
                                            Toast.LENGTH_LONG
                                    ).show();

                                }
                            });

                })
                .setNegativeButton("Batal", null)
                .show();
    }

    private void showEditDialog(Barang barang) {

        View view = LayoutInflater.from(this)
                .inflate(R.layout.dialog_edit_barang, null);

        EditText etKode = view.findViewById(R.id.etKode);
        EditText etNama = view.findViewById(R.id.etNama);
        EditText etKategori = view.findViewById(R.id.etKategori);
        EditText etStok = view.findViewById(R.id.etStok);
        EditText etSatuan = view.findViewById(R.id.etSatuan);

        etKode.setText(barang.getKodeBarang());
        etNama.setText(barang.getNamaBarang());
        etKategori.setText(barang.getKategori());
        etStok.setText(String.valueOf(barang.getStok()));
        etSatuan.setText(barang.getSatuan());

        new AlertDialog.Builder(this)
                .setTitle("Edit Barang")
                .setView(view)
                .setPositiveButton("Simpan", (dialog, which) -> {

                    ApiService api = RetrofitClient
                            .getClient()
                            .create(ApiService.class);

                    api.editBarang(
                            String.valueOf(barang.getId()),
                            etKode.getText().toString(),
                            etNama.getText().toString(),
                            etKategori.getText().toString(),
                            etStok.getText().toString(),
                            etSatuan.getText().toString()
                    ).enqueue(new Callback<ResponseBody>() {

                        @Override
                        public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {

                            Toast.makeText(
                                    BarangActivity.this,
                                    "Data berhasil diubah",
                                    Toast.LENGTH_SHORT
                            ).show();

                            loadBarang();

                        }

                        @Override
                        public void onFailure(Call<ResponseBody> call, Throwable t) {

                            Toast.makeText(
                                    BarangActivity.this,
                                    "Gagal : " + t.getMessage(),
                                    Toast.LENGTH_LONG
                            ).show();

                        }

                    });

                })
                .setNegativeButton("Batal", null)
                .show();

    }

}