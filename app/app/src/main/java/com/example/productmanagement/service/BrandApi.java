package com.example.productmanagement.service;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface BrandApi {
    @GET("brand/getAll")
    Call<JsonArray> getBrandList();

    @GET("brand/get/{id}")
    Call<JsonObject> getBrand(@Path("id") int brandId);

    @POST("brand/insert")
    void insertBrand(@Body JsonObject brand);

    @POST("brand/update")
    void updateBrand(@Body JsonObject brand);

    @POST("delete")
    void deleteBrand(int brandId);
}
