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
import com.inventoryku.adapter.BarangKeluarAdapter;
import com.inventoryku.api.ApiService;
import com.inventoryku.api.RetrofitClient;
import com.inventoryku.model.BarangKeluar;

import java.util.List;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class BarangKeluarActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    FloatingActionButton fabTambahKeluar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_barang_keluar);

        recyclerView = findViewById(R.id.recyclerBarangKeluar);
        fabTambahKeluar = findViewById(R.id.fabTambahKeluar);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        fabTambahKeluar.setOnClickListener(v ->
                startActivity(new Intent(
                        BarangKeluarActivity.this,
                        TambahBarangKeluarActivity.class
                )));

        loadData();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }

    private void loadData() {

        ApiService api = RetrofitClient
                .getClient()
                .create(ApiService.class);

        api.getBarangKeluar().enqueue(new Callback<List<BarangKeluar>>() {

            @Override
            public void onResponse(Call<List<BarangKeluar>> call,
                                   Response<List<BarangKeluar>> response) {

                if (response.isSuccessful() && response.body() != null) {

                    BarangKeluarAdapter adapter =
                            new BarangKeluarAdapter(
                                    response.body(),
                                    new BarangKeluarAdapter.OnBarangKeluarClick() {

                                        @Override
                                        public void onEdit(BarangKeluar barang) {
                                            showEditDialog(barang);
                                        }

                                        @Override
                                        public void onDelete(BarangKeluar barang) {
                                            confirmDelete(barang);
                                        }

                                    });

                    recyclerView.setAdapter(adapter);

                }

            }

            @Override
            public void onFailure(Call<List<BarangKeluar>> call,
                                  Throwable t) {

                t.printStackTrace();

            }

        });

    }

    private void confirmDelete(BarangKeluar barang) {
        new AlertDialog.Builder(this)
                .setTitle("Konfirmasi")
                .setMessage("Yakin ingin menghapus riwayat barang keluar " + barang.getNamaBarang() + "?")
                .setPositiveButton("Ya", (dialog, which) -> {
                    ApiService api = RetrofitClient.getClient().create(ApiService.class);
                    api.hapusBarangKeluar(String.valueOf(barang.getId())).enqueue(new Callback<ResponseBody>() {
                        @Override
                        public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                            Toast.makeText(BarangKeluarActivity.this, "Data berhasil dihapus", Toast.LENGTH_SHORT).show();
                            loadData();
                        }

                        @Override
                        public void onFailure(Call<ResponseBody> call, Throwable t) {
                            Toast.makeText(BarangKeluarActivity.this, "Gagal : " + t.getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    });
                })
                .setNegativeButton("Batal", null)
                .show();
    }

    private void showEditDialog(BarangKeluar barang) {
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_edit_barang_keluar, null);

        TextView tvNama = view.findViewById(R.id.tvNamaBarang);
        EditText etTanggal = view.findViewById(R.id.etTanggal);
        EditText etJumlah = view.findViewById(R.id.etJumlah);

        tvNama.setText(barang.getNamaBarang());
        etTanggal.setText(barang.getTanggal());
        etJumlah.setText(String.valueOf(barang.getJumlah()));

        new AlertDialog.Builder(this)
                .setTitle("Edit Barang Keluar")
                .setView(view)
                .setPositiveButton("Simpan", (dialog, which) -> {
                    ApiService api = RetrofitClient.getClient().create(ApiService.class);
                    api.editBarangKeluar(
                            String.valueOf(barang.getId()),
                            etTanggal.getText().toString(),
                            etJumlah.getText().toString()
                    ).enqueue(new Callback<ResponseBody>() {
                        @Override
                        public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                            Toast.makeText(BarangKeluarActivity.this, "Data berhasil diubah", Toast.LENGTH_SHORT).show();
                            loadData();
                        }

                        @Override
                        public void onFailure(Call<ResponseBody> call, Throwable t) {
                            Toast.makeText(BarangKeluarActivity.this, "Gagal : " + t.getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    });
                })
                .setNegativeButton("Batal", null)
                .show();
    }
}
