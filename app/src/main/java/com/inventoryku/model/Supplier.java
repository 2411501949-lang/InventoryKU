package com.inventoryku.model;

import com.google.gson.annotations.SerializedName;

public class Supplier {

    @SerializedName("id")
    private int id;

    @SerializedName("nama_supplier")
    private String namaSupplier;

    @SerializedName("alamat")
    private String alamat;

    @SerializedName("telepon")
    private String telepon;

    public int getId() {
        return id;
    }

    public String getNamaSupplier() {
        return namaSupplier;
    }

    public String getAlamat() {
        return alamat;
    }

    public String getTelepon() {
        return telepon;
    }
}