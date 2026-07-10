package com.inventoryku.api;

import com.inventoryku.model.Dashboard;

import com.inventoryku.model.Riwayat;

import com.inventoryku.model.BarangKeluar;

import com.inventoryku.model.Supplier;

import com.inventoryku.model.BarangMasuk;

import com.inventoryku.model.Barang;

import java.util.List;

import retrofit2.http.POST;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.Field;

import okhttp3.ResponseBody;

import retrofit2.Call;
import retrofit2.http.GET;

public interface ApiService {

    @GET("dashboard.php")
    Call<Dashboard> getDashboard();

    @GET("getRiwayat.php")
    Call<List<Riwayat>> getRiwayat();

    @GET("getBarangKeluar.php")
    Call<List<BarangKeluar>> getBarangKeluar();

    @FormUrlEncoded
    @POST("tambahBarangKeluar.php")
    Call<ResponseBody> tambahBarangKeluar(

            @Field("id_barang") String idBarang,
            @Field("tanggal") String tanggal,
            @Field("jumlah") String jumlah

    );

    @FormUrlEncoded
    @POST("editBarangKeluar.php")
    Call<ResponseBody> editBarangKeluar(

            @Field("id") String id,
            @Field("tanggal") String tanggal,
            @Field("jumlah") String jumlah

    );

    @FormUrlEncoded
    @POST("hapusBarangKeluar.php")
    Call<ResponseBody> hapusBarangKeluar(

            @Field("id") String id

    );

    @GET("getSupplier.php")
    Call<List<Supplier>> getSupplier();

    @FormUrlEncoded
    @POST("tambahSupplier.php")
    Call<ResponseBody> tambahSupplier(

            @Field("nama_supplier") String nama,
            @Field("alamat") String alamat,
            @Field("telepon") String telepon
    );

    @FormUrlEncoded
    @POST("editSupplier.php")
    Call<ResponseBody> editSupplier(

            @Field("id") String id,
            @Field("nama_supplier") String nama,
            @Field("alamat") String alamat,
            @Field("telepon") String telepon
    );

    @FormUrlEncoded
    @POST("hapusSupplier.php")
    Call<ResponseBody> hapusSupplier(

            @Field("id") String id
    );

    @GET("getBarangMasuk.php")
    Call<List<BarangMasuk>> getBarangMasuk();

    @FormUrlEncoded
    @POST("tambahBarangMasuk.php")
    Call<ResponseBody> tambahBarangMasuk(

            @Field("id_barang") String idBarang,
            @Field("tanggal") String tanggal,
            @Field("jumlah") String jumlah

    );

    @FormUrlEncoded
    @POST("editBarangMasuk.php")
    Call<ResponseBody> editBarangMasuk(
            @Field("id") String id,
            @Field("tanggal") String tanggal,
            @Field("jumlah") String jumlah
    );

    @FormUrlEncoded
    @POST("hapusBarangMasuk.php")
    Call<ResponseBody> hapusBarangMasuk(
            @Field("id") String id
    );

    @GET("getBarang.php")
    Call<List<Barang>> getBarang();

    @FormUrlEncoded
    @POST("editBarang.php")
    Call<ResponseBody> editBarang(

            @Field("id") String id,
            @Field("kode_barang") String kode,
            @Field("nama_barang") String nama,
            @Field("kategori") String kategori,
            @Field("stok") String stok,
            @Field("satuan") String satuan

    );

    @FormUrlEncoded
    @POST("hapusBarang.php")
    Call<ResponseBody> hapusBarang(

            @Field("id") String id

    );

    @FormUrlEncoded
    @POST("tambahBarang.php")
    Call<ResponseBody> tambahBarang(

            @Field("kode_barang") String kode,

            @Field("nama_barang") String nama,

            @Field("kategori") String kategori,

            @Field("stok") String stok,

            @Field("satuan") String satuan



    );

    @FormUrlEncoded
    @POST("login.php")
    Call<ResponseBody> login(
            @Field("username") String username,
            @Field("password") String password
    );
}