package com.example.productmanagement.service;

import com.google.gson.JsonObject;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface InventoryHistoryApi {
    @GET("inventoryHistory/getAll")
    Call<JsonObject> getInventoryHistoryList();

    @GET("inventoryHistory/get")
    Call<JsonObject> getInventoryHistory(int inventoryHistoryId);

    @POST("inventoryHistory/insert")
    Call<JsonObject> insertInventoryHistory(@Body JsonObject inventoryHistory);

    @POST("update")
    Call<JsonObject> updateInventoryHistory(@Body JsonObject inventoryHistory);

    @POST("delete")
    void deleteInventoryHistory(int inventoryHistoryId);

    @POST("inventoryHistory/notifyAdmin")
    Call<JsonObject> notifyAdmin(@Body JsonObject inventoryHistory);

}
