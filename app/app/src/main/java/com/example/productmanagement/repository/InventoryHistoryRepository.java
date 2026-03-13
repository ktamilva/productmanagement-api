package com.example.productmanagement.repository;

import androidx.lifecycle.MutableLiveData;

import com.example.productmanagement.application.ProductManagementApplication;
import com.example.productmanagement.datamodel.AppResponse;
import com.example.productmanagement.datamodel.InventoryHistory;
import com.example.productmanagement.datamodel.InventoryNotification;
import com.example.productmanagement.service.InventoryHistoryApi;
import com.example.productmanagement.service.RetrofitService;
import com.google.gson.Gson;
import com.google.gson.JsonObject;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class InventoryHistoryRepository {
    private static InventoryHistoryRepository inventoryHistoryRepository;

    public static InventoryHistoryRepository getInstance(){
        if (inventoryHistoryRepository == null){
            inventoryHistoryRepository = new InventoryHistoryRepository();
        }
        return inventoryHistoryRepository;
    }

    private InventoryHistoryApi inventoryHistoryApi;

    public InventoryHistoryRepository(){
        inventoryHistoryApi = RetrofitService.createService(InventoryHistoryApi.class);
    }

    public MutableLiveData<List<InventoryHistory>> getInventoryHistoryList(){
        final MutableLiveData<List<InventoryHistory>> inventoryHistoryListData = new MutableLiveData<>();
        Call<JsonObject> _getInventoryHistorylist=inventoryHistoryApi.getInventoryHistoryList();
        _getInventoryHistorylist.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call,
                                   Response<JsonObject> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    List<InventoryHistory> inventoryHistoryResponse = Arrays.asList(new Gson().fromJson(response.body().toString(), InventoryHistory[].class));

                    inventoryHistoryListData.setValue(inventoryHistoryResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                inventoryHistoryListData.setValue(null);
            }
        });
        return inventoryHistoryListData;
    }

    public MutableLiveData<InventoryHistory> getInventoryHistory(int inventoryHistoryID){
        final MutableLiveData<InventoryHistory> inventoryHistoryData = new MutableLiveData<>();
        Call<JsonObject> _getInventoryHistory=inventoryHistoryApi.getInventoryHistory(inventoryHistoryID);
        _getInventoryHistory.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call,
                                   Response<JsonObject> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    InventoryHistory inventoryHistoryResponse = new Gson().fromJson(response.body().toString(), InventoryHistory.class);

                    inventoryHistoryData.setValue(inventoryHistoryResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                inventoryHistoryData.setValue(null);
            }
        });
        return inventoryHistoryData;
    }

    public MutableLiveData<InventoryHistory> insertInventoryHistory(InventoryHistory inventoryHistory){
        final MutableLiveData<InventoryHistory> inventoryHistoryData = new MutableLiveData<>();
        Call<JsonObject> _getInventoryHistory=inventoryHistoryApi.insertInventoryHistory(new Gson().fromJson(inventoryHistory.toString(), JsonObject.class));
        _getInventoryHistory.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call,
                                   Response<JsonObject> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    InventoryHistory inventoryHistoryResponse = new Gson().fromJson(response.body().toString(), InventoryHistory.class);

                    inventoryHistoryData.setValue(inventoryHistoryResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                inventoryHistoryData.setValue(null);
            }
        });
        return inventoryHistoryData;
    }

    public MutableLiveData<InventoryHistory> updateInventoryHistory(InventoryHistory inventoryHistory){

        final MutableLiveData<InventoryHistory> inventoryHistoryData = new MutableLiveData<>();
        Call<JsonObject> _getInventoryHistory=inventoryHistoryApi.updateInventoryHistory(new Gson().fromJson(inventoryHistory.toString(), JsonObject.class));
        _getInventoryHistory.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call,
                                   Response<JsonObject> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    InventoryHistory inventoryHistoryResponse = new Gson().fromJson(response.body().toString(), InventoryHistory.class);

                    inventoryHistoryData.setValue(inventoryHistoryResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                inventoryHistoryData.setValue(null);
            }
        });
        return inventoryHistoryData;
    }


    public MutableLiveData<AppResponse> notifyAdmin(InventoryNotification inventoryNotification){

        final MutableLiveData<AppResponse> inventoryHistoryData = new MutableLiveData<>();
        Call<JsonObject> _getInventoryHistory=inventoryHistoryApi.notifyAdmin(new Gson().fromJson(inventoryNotification.toString(), JsonObject.class));
        _getInventoryHistory.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call,
                                   Response<JsonObject> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    AppResponse inventoryHistoryResponse = new Gson().fromJson(response.body().toString(), AppResponse.class);

                    inventoryHistoryData.setValue(inventoryHistoryResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                inventoryHistoryData.setValue(null);
            }
        });
        return inventoryHistoryData;
    }

    public void deleteInventoryHistory(int inventoryHistoryId){
        inventoryHistoryApi.deleteInventoryHistory(inventoryHistoryId);
    }
}
