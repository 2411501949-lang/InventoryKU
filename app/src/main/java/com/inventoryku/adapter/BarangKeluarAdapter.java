package com.inventoryku.adapter;

import android.widget.Button;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.inventoryku.R;
import com.inventoryku.model.BarangKeluar;

import java.util.List;

public class BarangKeluarAdapter extends RecyclerView.Adapter<BarangKeluarAdapter.ViewHolder>{

    List<BarangKeluar> list;

    public interface OnBarangKeluarClick{
        void onEdit(BarangKeluar barang);
        void onDelete(BarangKeluar barang);
    }

    private OnBarangKeluarClick listener;

    public BarangKeluarAdapter(List<BarangKeluar> list,
                               OnBarangKeluarClick listener){

        this.list = list;
        this.listener = listener;

    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent,int viewType){

        View view= LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_barang_keluar,parent,false);

        return new ViewHolder(view);

    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder,int position){

        BarangKeluar barang=list.get(position);

        holder.tvNama.setText(barang.getNamaBarang());
        holder.tvTanggal.setText(barang.getTanggal());
        holder.tvJumlah.setText("Jumlah : "+barang.getJumlah());
        holder.btnEdit.setOnClickListener(v -> {
            listener.onEdit(barang);
        });

        holder.btnHapus.setOnClickListener(v -> {
            listener.onDelete(barang);
        });

    }

    @Override
    public int getItemCount(){
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{

        TextView tvNama,tvTanggal,tvJumlah;
        Button btnEdit,btnHapus;

        public ViewHolder(@NonNull View itemView){
            super(itemView);

            tvNama=itemView.findViewById(R.id.tvNamaBarang);
            tvTanggal=itemView.findViewById(R.id.tvTanggal);
            tvJumlah=itemView.findViewById(R.id.tvJumlah);
            btnEdit=itemView.findViewById(R.id.btnEdit);
            btnHapus=itemView.findViewById(R.id.btnHapus);

        }

    }

}