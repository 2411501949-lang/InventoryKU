package com.inventoryku;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.inventoryku.adapter.RiwayatAdapter;
import com.inventoryku.api.ApiService;
import com.inventoryku.api.RetrofitClient;
import com.inventoryku.model.Riwayat;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RiwayatActivity extends AppCompatActivity {

    RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_riwayat);

        recyclerView = findViewById(R.id.recyclerRiwayat);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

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

        api.getRiwayat().enqueue(new Callback<List<Riwayat>>() {

            @Override
            public void onResponse(Call<List<Riwayat>> call,
                                   Response<List<Riwayat>> response) {

                if (response.isSuccessful() && response.body() != null) {

                    RiwayatAdapter adapter =
                            new RiwayatAdapter(response.body());

                    recyclerView.setAdapter(adapter);

                }

            }

            @Override
            public void onFailure(Call<List<Riwayat>> call,
                                  Throwable t) {

                t.printStackTrace();

            }

        });

    }

}