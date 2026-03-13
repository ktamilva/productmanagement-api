package com.example.productmanagement.repository;

import androidx.lifecycle.MutableLiveData;

import com.example.productmanagement.application.ProductManagementApplication;
import com.example.productmanagement.datamodel.CustomProductStock;
import com.example.productmanagement.datamodel.Stock;
import com.example.productmanagement.datamodel.StockNotification;
import com.example.productmanagement.service.StockApi;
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

public class StockRepository {
    private static StockRepository stockRepository;

    public static StockRepository getInstance(){
        if (stockRepository == null){
            stockRepository = new StockRepository();
        }
        return stockRepository;
    }

    private StockApi stockApi;

    public StockRepository(){
        stockApi = RetrofitService.createService(StockApi.class);
    }

    public MutableLiveData<List<Stock>> getStockList(){
        final MutableLiveData<List<Stock>> stockListData = new MutableLiveData<>();
        Call<JsonArray> _getStocklist=stockApi.getStockList();
        _getStocklist.enqueue(new Callback<JsonArray>() {
            @Override
            public void onResponse(Call<JsonArray> call,
                                   Response<JsonArray> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    List<Stock> stockResponse = Arrays.asList(new Gson().fromJson(response.body().toString(), Stock[].class));

                    stockListData.setValue(stockResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonArray> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                stockListData.setValue(null);
            }
        });
        return stockListData;
    }

    public MutableLiveData<List<StockNotification>> getNotificationList(){
        final MutableLiveData<List<StockNotification>> stockListData = new MutableLiveData<>();
        Call<JsonArray> _getStocklist=stockApi.getNotificationList();
        _getStocklist.enqueue(new Callback<JsonArray>() {
            @Override
            public void onResponse(Call<JsonArray> call,
                                   Response<JsonArray> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    List<StockNotification> stockResponse = Arrays.asList(new Gson().fromJson(response.body().toString(), StockNotification[].class));

                    stockListData.setValue(stockResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonArray> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                stockListData.setValue(null);
            }
        });
        return stockListData;
    }

    public MutableLiveData<Stock> getStock(int productId,int warehouseId){
        final MutableLiveData<Stock> stockData = new MutableLiveData<>();
        Call<JsonObject> _getStock=stockApi.getStock(productId,warehouseId);
        _getStock.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call,
                                   Response<JsonObject> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    Stock stockResponse = new Gson().fromJson(response.body().toString(), Stock.class);

                    stockData.setValue(stockResponse);
                }
                else if(response.code()==404){
                    stockData.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                stockData.setValue(null);
            }
        });
        return stockData;
    }

    public MutableLiveData<List<CustomProductStock>> getAllProductsWithStock(int warehouseId){
        final MutableLiveData<List<CustomProductStock>> stockData = new MutableLiveData<>();
        Call<JsonArray> _getStock=stockApi.getAllProductsWithStock(warehouseId);
        _getStock.enqueue(new Callback<JsonArray>() {
            @Override
            public void onResponse(Call<JsonArray> call,
                                   Response<JsonArray> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    List<CustomProductStock> stockResponse = Arrays.asList(new Gson().fromJson(response.body().toString(), CustomProductStock[].class));

                    stockData.setValue(stockResponse);
                }
                else if(response.code()==404){
                    stockData.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<JsonArray> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                stockData.setValue(null);
            }
        });
        return stockData;
    }

    public MutableLiveData<Stock> insertStock(Stock stock){
        final MutableLiveData<Stock> stockData = new MutableLiveData<>();
        Call<JsonObject> _getStock=stockApi.insertStock(new Gson().fromJson(stock.toString(), JsonObject.class));
        _getStock.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call,
                                   Response<JsonObject> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    Stock stockResponse = new Gson().fromJson(response.body().toString(), Stock.class);

                    stockData.setValue(stockResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                stockData.setValue(null);
            }
        });
        return stockData;
    }

    public MutableLiveData<Stock> updateStock(Stock stock){
        final MutableLiveData<Stock> stockData = new MutableLiveData<>();
        Call<JsonObject> _getStock=stockApi.updateStock(new Gson().fromJson(stock.toString(), JsonObject.class));
        _getStock.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call,
                                   Response<JsonObject> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    Stock stockResponse = new Gson().fromJson(response.body().toString(), Stock.class);

                    stockData.setValue(stockResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                stockData.setValue(null);
            }
        });
        return stockData;
    }

    public MutableLiveData<Stock> reduceStock(Stock stock){
        final MutableLiveData<Stock> stockData = new MutableLiveData<>();
        Call<JsonObject> _getStock=stockApi.reduceStock(new Gson().fromJson(stock.toString(), JsonObject.class));
        _getStock.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call,
                                   Response<JsonObject> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    Stock stockResponse = new Gson().fromJson(response.body().toString(), Stock.class);

                    stockData.setValue(stockResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                stockData.setValue(null);
            }
        });
        return stockData;
    }

    public void deleteStock(int stockId){
        stockApi.deleteStock(stockId);
    }
}
