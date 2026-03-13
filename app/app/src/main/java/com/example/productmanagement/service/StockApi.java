package com.example.productmanagement.service;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface StockApi {
    @GET("stock/getAll")
    Call<JsonArray> getStockList();

    @GET("stock/get/{productId}/{warehouseId}")
    Call<JsonObject> getStock(@Path("productId") int productId,@Path("warehouseId") int warehouseId);

    @GET("stock/getAllProductsWithStock/{warehouseId}")
    Call<JsonArray> getAllProductsWithStock(@Path("warehouseId") int warehouseId);

    @POST("stock/insert")
    Call<JsonObject> insertStock(@Body JsonObject stock);

    @POST("stock/update")
    Call<JsonObject> updateStock(@Body JsonObject stock);

    @POST("stock/reduceStock")
    Call<JsonObject> reduceStock(@Body JsonObject stock);

    @POST("delete")
    void deleteStock(int stockId);

    @GET("stock/notificationList")
    Call<JsonArray> getNotificationList();

}
