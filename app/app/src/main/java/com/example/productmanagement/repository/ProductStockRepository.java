package com.example.productmanagement.repository;

import androidx.lifecycle.MutableLiveData;

import com.example.productmanagement.application.ProductManagementApplication;
import com.example.productmanagement.datamodel.ProductStock;
import com.example.productmanagement.service.ProductStockApi;
import com.example.productmanagement.service.RetrofitService;
import com.google.gson.Gson;
import com.google.gson.JsonObject;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProductStockRepository {
    private static ProductStockRepository productStockRepository;

    public static ProductStockRepository getInstance(){
        if (productStockRepository == null){
            productStockRepository = new ProductStockRepository();
        }
        return productStockRepository;
    }

    private ProductStockApi productStockApi;

    public ProductStockRepository(){
        productStockApi = RetrofitService.createService(ProductStockApi.class);
    }

    public MutableLiveData<List<ProductStock>> getProductStockList(){
        final MutableLiveData<List<ProductStock>> productStockListData = new MutableLiveData<>();
        Call<JsonObject> _getProductStocklist=productStockApi.getProductStockList();
        _getProductStocklist.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call,
                                   Response<JsonObject> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    List<ProductStock> productStockResponse = Arrays.asList(new Gson().fromJson(response.body().toString(), ProductStock[].class));

                    productStockListData.setValue(productStockResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                productStockListData.setValue(null);
            }
        });
        return productStockListData;
    }

    public MutableLiveData<ProductStock> getProductStock(int productStockID){
        final MutableLiveData<ProductStock> productStockData = new MutableLiveData<>();
        Call<JsonObject> _getProductStock=productStockApi.getProductStock(productStockID);
        _getProductStock.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call,
                                   Response<JsonObject> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    ProductStock productStockResponse = new Gson().fromJson(response.body().toString(), ProductStock.class);

                    productStockData.setValue(productStockResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                productStockData.setValue(null);
            }
        });
        return productStockData;
    }

    public void insertProductStock(ProductStock productStock){
        productStockApi.insertProductStock(new Gson().fromJson(productStock.toString(), JsonObject.class));
    }

    public void updateProductStock(ProductStock productStock){
        productStockApi.updateProductStock(new Gson().fromJson(productStock.toString(), JsonObject.class));
    }

    public void deleteProductStock(int productStockId){
        productStockApi.deleteProductStock(productStockId);
    }
}
