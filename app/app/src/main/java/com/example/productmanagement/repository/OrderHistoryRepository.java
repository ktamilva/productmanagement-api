package com.example.productmanagement.repository;

import androidx.lifecycle.MutableLiveData;

import com.example.productmanagement.application.ProductManagementApplication;
import com.example.productmanagement.datamodel.AppResponse;
import com.example.productmanagement.datamodel.CustomOrderHistory;
import com.example.productmanagement.datamodel.OrderHistory;
import com.example.productmanagement.service.OrderHistoryApi;
import com.example.productmanagement.service.RetrofitService;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class OrderHistoryRepository {
    private static OrderHistoryRepository orderHistoryRepository;

    public static OrderHistoryRepository getInstance(){
        if (orderHistoryRepository == null){
            orderHistoryRepository = new OrderHistoryRepository();
        }
        return orderHistoryRepository;
    }

    private OrderHistoryApi orderHistoryApi;

    public OrderHistoryRepository(){
        orderHistoryApi = RetrofitService.createService(OrderHistoryApi.class);
    }

    public MutableLiveData<List<CustomOrderHistory>> getOrderHistoryList(){
        final MutableLiveData<List<CustomOrderHistory>> orderHistoryListData = new MutableLiveData<>();
        Call<JsonArray> _getOrderHistorylist=orderHistoryApi.getOrderHistoryList();
        _getOrderHistorylist.enqueue(new Callback<JsonArray>() {
            @Override
            public void onResponse(Call<JsonArray> call,
                                   Response<JsonArray> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    List<CustomOrderHistory> orderHistoryResponse = Arrays.asList(new Gson().fromJson(response.body().toString(), CustomOrderHistory[].class));

                    orderHistoryListData.setValue(orderHistoryResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonArray> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                orderHistoryListData.setValue(null);
            }
        });
        return orderHistoryListData;
    }

    public MutableLiveData<OrderHistory> getOrderHistory(int orderHistoryID){
        final MutableLiveData<OrderHistory> orderHistoryData = new MutableLiveData<>();
        Call<JsonObject> _getOrderHistory=orderHistoryApi.getOrderHistory(orderHistoryID);
        _getOrderHistory.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call,
                                   Response<JsonObject> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    OrderHistory orderHistoryResponse = new Gson().fromJson(response.body().toString(), OrderHistory.class);

                    orderHistoryData.setValue(orderHistoryResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                orderHistoryData.setValue(null);
            }
        });
        return orderHistoryData;
    }

    public MutableLiveData<OrderHistory> insertOrderHistory(OrderHistory orderHistory){

        final MutableLiveData<OrderHistory> orderHistoryData = new MutableLiveData<>();
        Call<JsonObject> _getOrderHistory=orderHistoryApi.insertOrderHistory(new Gson().fromJson(orderHistory.toString(), JsonObject.class));
        _getOrderHistory.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call,
                                   Response<JsonObject> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    OrderHistory orderHistoryResponse = new Gson().fromJson(response.body().toString(), OrderHistory.class);

                    orderHistoryData.setValue(orderHistoryResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                orderHistoryData.setValue(null);
            }
        });
        return orderHistoryData;
    }

    public MutableLiveData<OrderHistory> updateOrderHistory(OrderHistory orderHistory) {

        final MutableLiveData<OrderHistory> orderHistoryData = new MutableLiveData<>();
        Call<JsonObject> _getOrderHistory=orderHistoryApi.updateOrderHistory(new Gson().fromJson(orderHistory.toString(), JsonObject.class));
        _getOrderHistory.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call,
                                   Response<JsonObject> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    OrderHistory orderHistoryResponse = new Gson().fromJson(response.body().toString(), OrderHistory.class);

                    orderHistoryData.setValue(orderHistoryResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                orderHistoryData.setValue(null);
            }
        });
        return orderHistoryData;
    }

    public void deleteOrderHistory(int orderHistoryId){
        orderHistoryApi.deleteOrderHistory(orderHistoryId);
    }


    public MutableLiveData<AppResponse> sendOrderToAdmin(CustomOrderHistory customOrderHistory){
        final MutableLiveData<AppResponse> orderHistoryData = new MutableLiveData<>();
        Call<JsonObject> _getOrderHistory=orderHistoryApi.sendOrderToAdmin(new Gson().fromJson(customOrderHistory.toString(), JsonObject.class));
        _getOrderHistory.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call,
                                   Response<JsonObject> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    AppResponse orderHistoryResponse = new Gson().fromJson(response.body().toString(), AppResponse.class);

                    orderHistoryData.setValue(orderHistoryResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                orderHistoryData.setValue(null);
            }
        });
        return orderHistoryData;
    }
}
