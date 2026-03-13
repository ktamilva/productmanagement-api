package com.example.productmanagement.service;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface ColorApi {
    @GET("color/getAll")
    Call<JsonArray> getColorList();

    @GET("color/get/{id}")
    Call<JsonObject> getColor(@Path("id") int colorId);

    @POST("color/insert")
    void insertColor(@Body JsonObject color);

    @POST("color/update")
    void updateColor(@Body JsonObject color);

    @POST("delete")
    void deleteColor(int colorId);
}
