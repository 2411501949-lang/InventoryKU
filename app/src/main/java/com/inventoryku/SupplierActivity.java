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

import com.inventoryku.adapter.SupplierAdapter;
import com.inventoryku.api.ApiService;
import com.inventoryku.api.RetrofitClient;
import com.inventoryku.model.Supplier;

import java.util.List;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SupplierActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    FloatingActionButton fabTambahSupplier;

    SupplierAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_supplier);

        recyclerView = findViewById(R.id.recyclerSupplier);
        fabTambahSupplier=findViewById(R.id.fabTambahSupplier);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        fabTambahSupplier.setOnClickListener(v ->
                startActivity(new Intent(
                        SupplierActivity.this,
                        TambahSupplierActivity.class)));

        loadSupplier();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadSupplier();
    }

    private void loadSupplier() {

        ApiService api = RetrofitClient
                .getClient()
                .create(ApiService.class);

        api.getSupplier().enqueue(new Callback<List<Supplier>>() {

            @Override
            public void onResponse(Call<List<Supplier>> call,
                                   Response<List<Supplier>> response) {

                if (response.isSuccessful() && response.body() != null) {

                    adapter = new SupplierAdapter(
                            response.body(),
                            new SupplierAdapter.OnSupplierClick() {

                                @Override
                                public void onEdit(Supplier supplier) {
                                    showEditDialog(supplier);
                                }

                                @Override
                                public void onDelete(Supplier supplier) {
                                    confirmDelete(supplier);
                                }
                            });

                    recyclerView.setAdapter(adapter);

                }

            }

            @Override
            public void onFailure(Call<List<Supplier>> call,
                                  Throwable t) {

                Toast.makeText(
                        SupplierActivity.this,
                        t.getMessage(),
                        Toast.LENGTH_LONG
                ).show();

            }

        });

    }

    private void confirmDelete(Supplier supplier) {

        new AlertDialog.Builder(this)
                .setTitle("Konfirmasi")
                .setMessage("Hapus supplier " + supplier.getNamaSupplier() + "?")
                .setPositiveButton("Ya", (dialog, which) -> {

                    ApiService api = RetrofitClient
                            .getClient()
                            .create(ApiService.class);

                    api.hapusSupplier(String.valueOf(supplier.getId()))
                            .enqueue(new Callback<ResponseBody>() {

                                @Override
                                public void onResponse(Call<ResponseBody> call,
                                                       Response<ResponseBody> response) {

                                    Toast.makeText(
                                            SupplierActivity.this,
                                            "Supplier berhasil dihapus",
                                            Toast.LENGTH_SHORT
                                    ).show();

                                    loadSupplier();

                                }

                                @Override
                                public void onFailure(Call<ResponseBody> call,
                                                      Throwable t) {

                                    Toast.makeText(
                                            SupplierActivity.this,
                                            t.getMessage(),
                                            Toast.LENGTH_LONG
                                    ).show();

                                }

                            });

                })
                .setNegativeButton("Batal", null)
                .show();

    }

    private void showEditDialog(Supplier supplier) {

        View view = LayoutInflater.from(this)
                .inflate(R.layout.dialog_edit_supplier, null);

        EditText etNama = view.findViewById(R.id.etNamaSupplier);
        EditText etAlamat = view.findViewById(R.id.etAlamatSupplier);
        EditText etTelepon = view.findViewById(R.id.etTeleponSupplier);

        etNama.setText(supplier.getNamaSupplier());
        etAlamat.setText(supplier.getAlamat());
        etTelepon.setText(supplier.getTelepon());

        new AlertDialog.Builder(this)
                .setTitle("Edit Supplier")
                .setView(view)
                .setPositiveButton("Simpan", (dialog, which) -> {

                    ApiService api = RetrofitClient
                            .getClient()
                            .create(ApiService.class);

                    api.editSupplier(
                            String.valueOf(supplier.getId()),
                            etNama.getText().toString(),
                            etAlamat.getText().toString(),
                            etTelepon.getText().toString()
                    ).enqueue(new Callback<ResponseBody>() {

                        @Override
                        public void onResponse(Call<ResponseBody> call,
                                               Response<ResponseBody> response) {

                            Toast.makeText(
                                    SupplierActivity.this,
                                    "Supplier berhasil diubah",
                                    Toast.LENGTH_SHORT
                            ).show();

                            loadSupplier();

                        }

                        @Override
                        public void onFailure(Call<ResponseBody> call,
                                              Throwable t) {

                            Toast.makeText(
                                    SupplierActivity.this,
                                    t.getMessage(),
                                    Toast.LENGTH_LONG
                            ).show();

                        }

                    });

                })
                .setNegativeButton("Batal", null)
                .show();

    }

}