package com.example.productmanagement.service;

import com.google.gson.JsonObject;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface PaymentHistoryApi {
    @GET("paymenthistory/getAll")
    Call<JsonObject> getPaymentHistoryList();

    @GET("paymenthistory/get")
    Call<JsonObject> getPaymentHistory(int paymentHistoryId);

    @POST("paymentHistory/insert")
    Call<JsonObject> insertPaymentHistory(@Body JsonObject paymentHistory);

    @POST("paymenthistory/update")
    Call<JsonObject> updatePaymentHistory(@Body JsonObject paymentHistory);

    @POST("delete")
    void deletePaymentHistory(int paymentHistoryId);
}
