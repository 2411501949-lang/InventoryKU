package com.inventoryku.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.inventoryku.R;
import com.inventoryku.model.Supplier;

import java.util.List;

public class SupplierAdapter extends RecyclerView.Adapter<SupplierAdapter.ViewHolder> {

    List<Supplier> list;
    OnSupplierClick listener;

    public interface OnSupplierClick{
        void onEdit(Supplier supplier);
        void onDelete(Supplier supplier);
    }

    public SupplierAdapter(List<Supplier> list, OnSupplierClick listener){
        this.list = list;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_supplier,parent,false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        Supplier supplier = list.get(position);

        holder.tvNama.setText(supplier.getNamaSupplier());
        holder.tvAlamat.setText("Alamat : " + supplier.getAlamat());
        holder.tvTelepon.setText("Telepon : " + supplier.getTelepon());

        holder.btnEdit.setOnClickListener(v -> listener.onEdit(supplier));
        holder.btnHapus.setOnClickListener(v -> listener.onDelete(supplier));

    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{

        TextView tvNama,tvAlamat,tvTelepon;
        Button btnEdit,btnHapus;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvNama=itemView.findViewById(R.id.tvNama);
            tvAlamat=itemView.findViewById(R.id.tvAlamat);
            tvTelepon=itemView.findViewById(R.id.tvTelepon);

            btnEdit=itemView.findViewById(R.id.btnEdit);
            btnHapus=itemView.findViewById(R.id.btnHapus);

        }
    }

}