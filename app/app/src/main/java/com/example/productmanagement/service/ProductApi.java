package com.example.productmanagement.service;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface ProductApi {
    @GET("product/getAll")
    Call<JsonArray> getProductList();

    @GET("product/get/{id}")
    Call<JsonObject> getProduct(@Path("id") int productId);

    @POST("product/insert")
    Call<JsonObject> insertProduct(@Body JsonObject product);

    @POST("product/update")
    Call<JsonObject> updateProduct(@Body JsonObject product);

    @POST("product/delete")
    Call<JsonObject> deleteProduct(@Body JsonObject product);
}
