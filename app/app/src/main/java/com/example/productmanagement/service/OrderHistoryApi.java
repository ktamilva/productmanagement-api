package com.example.productmanagement.service;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface OrderHistoryApi {
    @GET("orderHistory/getAll")
    Call<JsonArray> getOrderHistoryList();

    @GET("orderHistory/get/{id}")
    Call<JsonObject> getOrderHistory(@Path("id") int orderHistoryId);

    @POST("orderHistory/insert")
    Call<JsonObject> insertOrderHistory(@Body JsonObject orderHistory);

    @POST("orderHistory/update")
    Call<JsonObject> updateOrderHistory(@Body JsonObject orderHistory);

    @POST("delete")
    void deleteOrderHistory(int orderHistoryId);

    @POST("orderHistory/sendOrderToAdmin")
    Call<JsonObject> sendOrderToAdmin(@Body JsonObject orderHistory);
}
