package com.example.productmanagement.repository;

import androidx.lifecycle.MutableLiveData;

import com.example.productmanagement.application.ProductManagementApplication;
import com.example.productmanagement.datamodel.Warehouse;
import com.example.productmanagement.service.WarehouseApi;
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

public class WarehouseRepository {
    private static WarehouseRepository warehouseRepository;

    public static WarehouseRepository getInstance(){
        if (warehouseRepository == null){
            warehouseRepository = new WarehouseRepository();
        }
        return warehouseRepository;
    }

    private WarehouseApi warehouseApi;

    public WarehouseRepository(){
        warehouseApi = RetrofitService.createService(WarehouseApi.class);
    }

    public MutableLiveData<List<Warehouse>> getWarehouseList(){
        final MutableLiveData<List<Warehouse>> warehouseListData = new MutableLiveData<>();
        Call<JsonArray> _getWarehouselist=warehouseApi.getWarehouseList();
        _getWarehouselist.enqueue(new Callback<JsonArray>() {
            @Override
            public void onResponse(Call<JsonArray> call,
                                   Response<JsonArray> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    List<Warehouse> warehouseResponse = Arrays.asList(new Gson().fromJson(response.body().toString(), Warehouse[].class));

                    warehouseListData.setValue(warehouseResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonArray> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                warehouseListData.setValue(null);
            }
        });
        return warehouseListData;
    }

    public MutableLiveData<Warehouse> getWarehouse(int warehouseID){
        final MutableLiveData<Warehouse> warehouseData = new MutableLiveData<>();
        Call<JsonObject> _getWarehouse=warehouseApi.getWarehouse(warehouseID);
        _getWarehouse.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call,
                                   Response<JsonObject> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    Warehouse warehouseResponse = new Gson().fromJson(response.body().toString(), Warehouse.class);

                    warehouseData.setValue(warehouseResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                warehouseData.setValue(null);
            }
        });
        return warehouseData;
    }

    public void insertWarehouse(Warehouse warehouse){
        warehouseApi.insertWarehouse(new Gson().fromJson(warehouse.toString(), JsonObject.class));
    }

    public void updateWarehouse(Warehouse warehouse){
        warehouseApi.updateWarehouse(new Gson().fromJson(warehouse.toString(), JsonObject.class));
    }

    public void deleteWarehouse(int warehouseId){
        warehouseApi.deleteWarehouse(warehouseId);
    }
}
