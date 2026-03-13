package com.example.productmanagement.service;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface ProductPriceApi {
    @GET("productPrice/getAll")
    Call<JsonObject> getProductPriceList();

    @GET("productPrice/get/{productId}/{warehouseId}")
    Call<JsonObject> getProductPrice(@Path("productId") int productId, @Path("warehouseId") int warehouseId);

    @GET("productPrice/getAllProductsWithPrice/{warehouseId}")
    Call<JsonArray> getAllProductsWithPrice(@Path("warehouseId") int warehouseId);

    @POST("productPrice/insert")
    Call<JsonObject> insertProductPrice(@Body JsonObject productPrice);

    @POST("productPrice/update")
    Call<JsonObject> updateProductPrice(@Body JsonObject productPrice);

    @POST("delete")
    void deleteProductPrice(int productPriceId);
}
