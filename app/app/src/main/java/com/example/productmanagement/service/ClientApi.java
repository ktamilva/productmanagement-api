package com.example.productmanagement.service;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface ClientApi {
    @GET("client/getAll")
    Call<JsonArray> getClientList();

    @GET("client/get/{id}")
    Call<JsonObject> getClient(@Path("id") int clientId);

    @POST("client/insert")
    Call<JsonObject> insertClient(@Body JsonObject client);

    @POST("client/update")
    Call<JsonObject> updateClient(@Body JsonObject client);

    @POST("client/delete")
    Call<JsonObject> deleteClient(@Body JsonObject client);
}
