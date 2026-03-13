package com.example.productmanagement.service;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface AreaApi {
    @GET("area/getAll")
    Call<JsonArray> getAreaList();

    @GET("area/get/{id}")
    Call<JsonObject> getArea(@Path("id") int areaId);

    @POST("area/insert")
    void insertArea(@Body JsonObject area);

    @POST("area/update")
    void updateArea(@Body JsonObject area);

    @POST("area/delete")
    void deleteArea(int areaId);
}
