package com.inventoryku.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.inventoryku.R;
import com.inventoryku.model.BarangMasuk;

import java.util.List;

public class BarangMasukAdapter extends RecyclerView.Adapter<BarangMasukAdapter.ViewHolder>{

    List<BarangMasuk> list;

    public interface OnBarangMasukClick{
        void onEdit(BarangMasuk barang);
        void onDelete(BarangMasuk barang);
    }

    private OnBarangMasukClick listener;

    public BarangMasukAdapter(List<BarangMasuk> list,
                              OnBarangMasukClick listener){

        this.list = list;
        this.listener = listener;

    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view= LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_barang_masuk,parent,false);

        return new ViewHolder(view);

    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        BarangMasuk barang=list.get(position);

        holder.btnEdit.setOnClickListener(v -> {
            listener.onEdit(barang);
        });

        holder.btnHapus.setOnClickListener(v -> {
            listener.onDelete(barang);
        });

        holder.tvNama.setText(barang.getNamaBarang());
        holder.tvTanggal.setText(barang.getTanggal());
        holder.tvJumlah.setText("Jumlah : "+barang.getJumlah());

    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{

        TextView tvNama,tvTanggal,tvJumlah;
        Button btnEdit, btnHapus;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvNama=itemView.findViewById(R.id.tvNamaBarang);
            tvTanggal=itemView.findViewById(R.id.tvTanggal);
            tvJumlah=itemView.findViewById(R.id.tvJumlah);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnHapus = itemView.findViewById(R.id.btnHapus);

        }
    }

}