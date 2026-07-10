package com.inventoryku;

import androidx.appcompat.app.AlertDialog;
import com.inventoryku.session.SessionManager;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.inventoryku.api.ApiService;
import com.inventoryku.api.RetrofitClient;
import com.inventoryku.model.Dashboard;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    TextView tvTotalBarang,
            tvTotalSupplier,
            tvTotalMasuk,
            tvTotalKeluar;
    Button btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvTotalBarang = findViewById(R.id.tvTotalBarang);
        tvTotalSupplier = findViewById(R.id.tvTotalSupplier);
        tvTotalMasuk = findViewById(R.id.tvTotalMasuk);
        tvTotalKeluar = findViewById(R.id.tvTotalKeluar);
        btnLogout = findViewById(R.id.btnLogout);

        findViewById(R.id.btnBarang).setOnClickListener(v ->
                startActivity(new Intent(this, BarangActivity.class)));

        findViewById(R.id.btnSupplier).setOnClickListener(v ->
                startActivity(new Intent(this, SupplierActivity.class)));

        findViewById(R.id.btnMasuk).setOnClickListener(v ->
                startActivity(new Intent(this, BarangMasukActivity.class)));

        findViewById(R.id.btnKeluar).setOnClickListener(v ->
                startActivity(new Intent(this, BarangKeluarActivity.class)));

        findViewById(R.id.btnRiwayat).setOnClickListener(v ->
                startActivity(new Intent(this, RiwayatActivity.class)));

        btnLogout.setOnClickListener(v -> {
            new AlertDialog.Builder(MainActivity.this)
                    .setTitle("Logout")
                    .setMessage("Apakah Anda yakin ingin logout?")
                    .setPositiveButton("Ya", (dialog, which) -> {
                        SessionManager session = new SessionManager(MainActivity.this);
                        session.logout();

                        Intent intent = new Intent(MainActivity.this, LoginActivity.class);
                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        startActivity(intent);
                        finish();
                    })
                    .setNegativeButton("Batal", null)
                    .show();
        });

        loadDashboard();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadDashboard();
    }

    private void loadDashboard() {
        ApiService api = RetrofitClient
                .getClient()
                .create(ApiService.class);

        api.getDashboard().enqueue(new Callback<Dashboard>() {
            @Override
            public void onResponse(Call<Dashboard> call,
                                   Response<Dashboard> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Dashboard d = response.body();
                    tvTotalBarang.setText(" Total Barang : " + d.getTotalBarang());
                    tvTotalSupplier.setText(" Total Supplier : " + d.getTotalSupplier());
                    tvTotalMasuk.setText(" Barang Masuk : " + d.getTotalMasuk());
                    tvTotalKeluar.setText(" Barang Keluar : " + d.getTotalKeluar());
                }
            }

            @Override
            public void onFailure(Call<Dashboard> call,
                                  Throwable t) {
                t.printStackTrace();
            }
        });
    }
}
