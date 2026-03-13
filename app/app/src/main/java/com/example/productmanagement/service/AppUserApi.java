package com.example.productmanagement.service;

import com.google.gson.JsonObject;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface AppUserApi {
    @GET("getAll")
    Call<JsonObject> getAppUserList();

    @GET("get")
    Call<JsonObject> getAppUser(int appUserId);

    @POST("login")
    Call<JsonObject> login(@Body JsonObject appUser);

    @POST("insert")
    void insertAppUser(JsonObject appUser);

    @POST("update")
    void updateAppUser(JsonObject appUser);

    @POST("delete")
    void deleteAppUser(int appUserId);
}
