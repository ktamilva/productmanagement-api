package com.example.productmanagement.repository;

import androidx.lifecycle.MutableLiveData;

import com.example.productmanagement.application.ProductManagementApplication;
import com.example.productmanagement.datamodel.PaymentHistory;
import com.example.productmanagement.service.PaymentHistoryApi;
import com.example.productmanagement.service.RetrofitService;
import com.google.gson.Gson;
import com.google.gson.JsonObject;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PaymentHistoryRepository {
    private static PaymentHistoryRepository paymentHistoryRepository;

    public static PaymentHistoryRepository getInstance(){
        if (paymentHistoryRepository == null){
            paymentHistoryRepository = new PaymentHistoryRepository();
        }
        return paymentHistoryRepository;
    }

    private PaymentHistoryApi paymentHistoryApi;

    public PaymentHistoryRepository(){
        paymentHistoryApi = RetrofitService.createService(PaymentHistoryApi.class);
    }

    public MutableLiveData<List<PaymentHistory>> getPaymentHistoryList(){
        final MutableLiveData<List<PaymentHistory>> paymentHistoryListData = new MutableLiveData<>();
        Call<JsonObject> _getPaymentHistorylist=paymentHistoryApi.getPaymentHistoryList();
        _getPaymentHistorylist.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call,
                                   Response<JsonObject> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    List<PaymentHistory> paymentHistoryResponse = Arrays.asList(new Gson().fromJson(response.body().toString(), PaymentHistory[].class));

                    paymentHistoryListData.setValue(paymentHistoryResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                paymentHistoryListData.setValue(null);
            }
        });
        return paymentHistoryListData;
    }

    public MutableLiveData<PaymentHistory> getPaymentHistory(int paymentHistoryID){
        final MutableLiveData<PaymentHistory> paymentHistoryData = new MutableLiveData<>();
        Call<JsonObject> _getPaymentHistory=paymentHistoryApi.getPaymentHistory(paymentHistoryID);
        _getPaymentHistory.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call,
                                   Response<JsonObject> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    PaymentHistory paymentHistoryResponse = new Gson().fromJson(response.body().toString(), PaymentHistory.class);

                    paymentHistoryData.setValue(paymentHistoryResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                paymentHistoryData.setValue(null);
            }
        });
        return paymentHistoryData;
    }

    public MutableLiveData<PaymentHistory> insertPaymentHistory(PaymentHistory paymentHistory){

        final MutableLiveData<PaymentHistory> paymentHistoryData = new MutableLiveData<>();
        Call<JsonObject> _getPaymentHistory=paymentHistoryApi.insertPaymentHistory(new Gson().fromJson(paymentHistory.toString(), JsonObject.class));
        _getPaymentHistory.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call,
                                   Response<JsonObject> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    PaymentHistory paymentHistoryResponse = new Gson().fromJson(response.body().toString(), PaymentHistory.class);

                    paymentHistoryData.setValue(paymentHistoryResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                paymentHistoryData.setValue(null);
            }
        });
        return paymentHistoryData;
    }

    public void updatePaymentHistory(PaymentHistory paymentHistory){
        paymentHistoryApi.updatePaymentHistory(new Gson().fromJson(paymentHistory.toString(), JsonObject.class));
    }

    public void deletePaymentHistory(int paymentHistoryId){
        paymentHistoryApi.deletePaymentHistory(paymentHistoryId);
    }
}
