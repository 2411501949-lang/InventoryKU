package com.inventoryku.adapter;

import android.widget.Button;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.inventoryku.R;
import com.inventoryku.model.Barang;

import java.util.List;

public class BarangAdapter extends RecyclerView.Adapter<BarangAdapter.ViewHolder>{

    List<Barang> list;

    public interface OnBarangClick {
        void onEdit(Barang barang);
        void onDelete(Barang barang);
    }

    private OnBarangClick listener;

    public BarangAdapter(List<Barang> list,
                         OnBarangClick listener){

        this.list=list;
        this.listener=listener;

    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_barang,parent,false);

        return new ViewHolder(view);

    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        Barang barang = list.get(position);

        holder.tvNama.setText(barang.getNamaBarang());

        holder.tvKode.setText("Kode : " + barang.getKodeBarang());

        holder.tvStok.setText(
                "Stok : " +
                        barang.getStok() +
                        " " +
                        barang.getSatuan()
        );

        if (barang.getStok() <= 5) {

            holder.tvStok.setTextColor(
                    Color.parseColor("#D32F2F"));

        } else {

            holder.tvStok.setTextColor(
                    Color.parseColor("#2E7D32"));

        }

        holder.tvKategori.setText("Kategori : " + barang.getKategori());

        holder.btnEdit.setOnClickListener(v -> {
            listener.onEdit(barang);
        });

        holder.btnHapus.setOnClickListener(v -> {
            listener.onDelete(barang);
        });

    }

    public void filterList(List<Barang> filter){

        list=filter;
        notifyDataSetChanged();

    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvNama, tvKode, tvKategori, tvStok;
        Button btnEdit, btnHapus;

        public ViewHolder(@NonNull View itemView) {

            super(itemView);

            tvNama = itemView.findViewById(R.id.tvNama);
            tvKode = itemView.findViewById(R.id.tvKode);
            tvKategori = itemView.findViewById(R.id.tvKategori);
            tvStok = itemView.findViewById(R.id.tvStok);

            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnHapus = itemView.findViewById(R.id.btnHapus);
        }
    }

}