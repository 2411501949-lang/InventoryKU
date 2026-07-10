package com.inventoryku.model;

import com.google.gson.annotations.SerializedName;

public class Riwayat {

    @SerializedName("nama_barang")
    private String namaBarang;

    @SerializedName("tanggal")
    private String tanggal;

    @SerializedName("jumlah")
    private int jumlah;

    @SerializedName("jenis")
    private String jenis;

    public String getNamaBarang() {
        return namaBarang;
    }

    public String getTanggal() {
        return tanggal;
    }

    public int getJumlah() {
        return jumlah;
    }

    public String getJenis() {
        return jenis;
    }

}