package com.inventoryku.model;

import com.google.gson.annotations.SerializedName;

public class BarangKeluar {

    @SerializedName("id")
    private int id;

    @SerializedName("nama_barang")
    private String namaBarang;

    @SerializedName("tanggal")
    private String tanggal;

    @SerializedName("jumlah")
    private int jumlah;

    public int getId() {
        return id;
    }

    public String getNamaBarang() {
        return namaBarang;
    }

    public String getTanggal() {
        return tanggal;
    }

    public int getJumlah() {
        return jumlah;
    }

}