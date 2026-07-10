package com.inventoryku.model;

import com.google.gson.annotations.SerializedName;

public class Dashboard {

    @SerializedName("total_barang")
    private int totalBarang;

    @SerializedName("total_supplier")
    private int totalSupplier;

    @SerializedName("total_masuk")
    private int totalMasuk;

    @SerializedName("total_keluar")
    private int totalKeluar;

    public int getTotalBarang() {
        return totalBarang;
    }

    public int getTotalSupplier() {
        return totalSupplier;
    }

    public int getTotalMasuk() {
        return totalMasuk;
    }

    public int getTotalKeluar() {
        return totalKeluar;
    }

}