package com.example.productmanagement.service;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface WarehouseApi {
    @GET("warehouse/getAll")
    Call<JsonArray> getWarehouseList();

    @GET("warehouse/get/{id}")
    Call<JsonObject> getWarehouse(@Path("id") int warehouseId);

    @POST("insert")
    void insertWarehouse(JsonObject warehouse);

    @POST("update")
    void updateWarehouse(JsonObject warehouse);

    @POST("delete")
    void deleteWarehouse(int warehouseId);
}
