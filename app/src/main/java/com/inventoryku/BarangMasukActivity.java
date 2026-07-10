package com.inventoryku;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.inventoryku.adapter.BarangMasukAdapter;
import com.inventoryku.api.ApiService;
import com.inventoryku.api.RetrofitClient;
import com.inventoryku.model.BarangMasuk;

import java.util.List;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class BarangMasukActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    FloatingActionButton fabTambahMasuk;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_barang_masuk);

        recyclerView = findViewById(R.id.recyclerBarangMasuk);
        fabTambahMasuk = findViewById(R.id.fabTambahMasuk);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        fabTambahMasuk.setOnClickListener(v ->
                startActivity(new Intent(
                        BarangMasukActivity.this,
                        TambahBarangMasukActivity.class
                )));

        loadData();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }

    private void loadData() {

        ApiService api = RetrofitClient.getClient().create(ApiService.class);

        api.getBarangMasuk().enqueue(new Callback<List<BarangMasuk>>() {

            @Override
            public void onResponse(Call<List<BarangMasuk>> call, Response<List<BarangMasuk>> response) {

                if (response.isSuccessful() && response.body() != null) {

                    BarangMasukAdapter adapter = new BarangMasukAdapter(
                            response.body(),
                            new BarangMasukAdapter.OnBarangMasukClick() {

                                @Override
                                public void onEdit(BarangMasuk barang) {
                                    showEditDialog(barang);
                                }

                                @Override
                                public void onDelete(BarangMasuk barang) {
                                    confirmDelete(barang);
                                }

                            });

                    recyclerView.setAdapter(adapter);

                }

            }

            @Override
            public void onFailure(Call<List<BarangMasuk>> call, Throwable t) {

            }

        });

    }

    private void confirmDelete(BarangMasuk barang) {
        new AlertDialog.Builder(this)
                .setTitle("Konfirmasi")
                .setMessage("Yakin ingin menghapus riwayat barang masuk " + barang.getNamaBarang() + "?")
                .setPositiveButton("Ya", (dialog, which) -> {
                    ApiService api = RetrofitClient.getClient().create(ApiService.class);
                    api.hapusBarangMasuk(String.valueOf(barang.getId())).enqueue(new Callback<ResponseBody>() {
                        @Override
                        public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                            Toast.makeText(BarangMasukActivity.this, "Data berhasil dihapus", Toast.LENGTH_SHORT).show();
                            loadData();
                        }

                        @Override
                        public void onFailure(Call<ResponseBody> call, Throwable t) {
                            Toast.makeText(BarangMasukActivity.this, "Gagal : " + t.getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    });
                })
                .setNegativeButton("Batal", null)
                .show();
    }

    private void showEditDialog(BarangMasuk barang) {
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_edit_barang_masuk, null);

        TextView tvNama = view.findViewById(R.id.tvNamaBarang);
        EditText etTanggal = view.findViewById(R.id.etTanggal);
        EditText etJumlah = view.findViewById(R.id.etJumlah);

        tvNama.setText(barang.getNamaBarang());
        etTanggal.setText(barang.getTanggal());
        etJumlah.setText(String.valueOf(barang.getJumlah()));

        new AlertDialog.Builder(this)
                .setTitle("Edit Barang Masuk")
                .setView(view)
                .setPositiveButton("Simpan", (dialog, which) -> {
                    ApiService api = RetrofitClient.getClient().create(ApiService.class);
                    api.editBarangMasuk(
                            String.valueOf(barang.getId()),
                            etTanggal.getText().toString(),
                            etJumlah.getText().toString()
                    ).enqueue(new Callback<ResponseBody>() {
                        @Override
                        public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                            Toast.makeText(BarangMasukActivity.this, "Data berhasil diubah", Toast.LENGTH_SHORT).show();
                            loadData();
                        }

                        @Override
                        public void onFailure(Call<ResponseBody> call, Throwable t) {
                            Toast.makeText(BarangMasukActivity.this, "Gagal : " + t.getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    });
                })
                .setNegativeButton("Batal", null)
                .show();
    }
}
