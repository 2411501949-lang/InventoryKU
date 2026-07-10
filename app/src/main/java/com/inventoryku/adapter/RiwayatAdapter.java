package com.inventoryku.adapter;

import android.graphics.Color;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.inventoryku.R;
import com.inventoryku.model.Riwayat;

import java.util.List;

public class RiwayatAdapter extends RecyclerView.Adapter<RiwayatAdapter.ViewHolder>{

    List<Riwayat> list;

    public RiwayatAdapter(List<Riwayat> list){
        this.list=list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent,int viewType){

        View view= LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_riwayat,parent,false);

        return new ViewHolder(view);

    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder,int position){

        Riwayat r=list.get(position);

        holder.tvNama.setText(r.getNamaBarang());
        holder.tvTanggal.setText(r.getTanggal());

        if(r.getJenis().equalsIgnoreCase("Masuk")){

            holder.tvIcon.setText("📥");
            holder.tvJenis.setText("Barang Masuk");
            holder.tvJenis.setTextColor(Color.parseColor("#2E7D32"));
            holder.tvJumlah.setText("+ " + r.getJumlah());

        }else{

            holder.tvIcon.setText("📤");
            holder.tvJenis.setText("Barang Keluar");
            holder.tvJenis.setTextColor(Color.parseColor("#D32F2F"));
            holder.tvJumlah.setText("- " + r.getJumlah());

        }

    }

    @Override
    public int getItemCount(){

        return list.size();

    }

    public static class ViewHolder extends RecyclerView.ViewHolder{

        TextView tvNama,tvTanggal,tvJenis,tvJumlah,tvIcon;

        public ViewHolder(@NonNull View itemView){

            super(itemView);

            tvNama=itemView.findViewById(R.id.tvNamaBarang);
            tvTanggal=itemView.findViewById(R.id.tvTanggal);
            tvJenis=itemView.findViewById(R.id.tvJenis);
            tvJumlah=itemView.findViewById(R.id.tvJumlah);
            tvIcon=itemView.findViewById(R.id.tvIcon);

        }

    }

}