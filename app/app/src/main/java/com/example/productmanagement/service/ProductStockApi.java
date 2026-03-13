package com.example.productmanagement.service;

import com.google.gson.JsonObject;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface ProductStockApi {
    @GET("getAll")
    Call<JsonObject> getProductStockList();

    @GET("get")
    Call<JsonObject> getProductStock(int productStockId);

    @POST("insert")
    void insertProductStock(JsonObject productStock);

    @POST("update")
    void updateProductStock(JsonObject productStock);

    @POST("delete")
    void deleteProductStock(int productStockId);
}
