package com.example.productmanagement.repository;

import androidx.lifecycle.MutableLiveData;

import com.example.productmanagement.application.ProductManagementApplication;
import com.example.productmanagement.datamodel.CustomProductPrice;
import com.example.productmanagement.datamodel.ProductPrice;
import com.example.productmanagement.service.ProductPriceApi;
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

public class ProductPriceRepository {
    private static ProductPriceRepository productPriceRepository;

    public static ProductPriceRepository getInstance(){
        if (productPriceRepository == null){
            productPriceRepository = new ProductPriceRepository();
        }
        return productPriceRepository;
    }

    private ProductPriceApi productPriceApi;

    public ProductPriceRepository(){
        productPriceApi = RetrofitService.createService(ProductPriceApi.class);
    }

    public MutableLiveData<List<ProductPrice>> getProductPriceList(){
        final MutableLiveData<List<ProductPrice>> productPriceListData = new MutableLiveData<>();
        Call<JsonObject> _getProductPricelist=productPriceApi.getProductPriceList();
        _getProductPricelist.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call,
                                   Response<JsonObject> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    List<ProductPrice> productPriceResponse = Arrays.asList(new Gson().fromJson(response.body().toString(), ProductPrice[].class));

                    productPriceListData.setValue(productPriceResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                productPriceListData.setValue(null);
            }
        });
        return productPriceListData;
    }

    public MutableLiveData<ProductPrice> getProductPrice(int productId,int warehouseId){
        final MutableLiveData<ProductPrice> productPriceData = new MutableLiveData<>();
        Call<JsonObject> _getProductPrice=productPriceApi.getProductPrice(productId,warehouseId);
        _getProductPrice.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call,
                                   Response<JsonObject> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    ProductPrice productPriceResponse = new Gson().fromJson(response.body().toString(), ProductPrice.class);

                    productPriceData.setValue(productPriceResponse);
                }
                else if(response.code()==404){
                    productPriceData.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                productPriceData.setValue(null);
            }
        });
        return productPriceData;
    }


    public MutableLiveData<List<CustomProductPrice>> getAllProductsWithPrice(int warehouseId){
        final MutableLiveData<List<CustomProductPrice>> productPriceData = new MutableLiveData<>();
        Call<JsonArray> _getProductPrice=productPriceApi.getAllProductsWithPrice(warehouseId);
        _getProductPrice.enqueue(new Callback<JsonArray>() {
            @Override
            public void onResponse(Call<JsonArray> call,
                                   Response<JsonArray> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    List<CustomProductPrice> productPriceResponse = Arrays.asList(new Gson().fromJson(response.body().toString(), CustomProductPrice[].class));

                    productPriceData.setValue(productPriceResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonArray> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                productPriceData.setValue(null);
            }
        });
        return productPriceData;
    }

    public MutableLiveData<ProductPrice> insertProductPrice(ProductPrice productPrice){

        final MutableLiveData<ProductPrice> productPriceData = new MutableLiveData<>();
        Call<JsonObject> _getProductPrice=productPriceApi.insertProductPrice(new Gson().fromJson(productPrice.toString(), JsonObject.class));
        _getProductPrice.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call,
                                   Response<JsonObject> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    ProductPrice productPriceResponse = new Gson().fromJson(response.body().toString(), ProductPrice.class);

                    productPriceData.setValue(productPriceResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                productPriceData.setValue(null);
            }
        });
        return productPriceData;
    }

    public MutableLiveData<ProductPrice> updateProductPrice(ProductPrice productPrice){
        final MutableLiveData<ProductPrice> productPriceData = new MutableLiveData<>();
        Call<JsonObject> _getProductPrice=productPriceApi.updateProductPrice(new Gson().fromJson(productPrice.toString(), JsonObject.class));
        _getProductPrice.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call,
                                   Response<JsonObject> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    ProductPrice productPriceResponse = new Gson().fromJson(response.body().toString(), ProductPrice.class);

                    productPriceData.setValue(productPriceResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                productPriceData.setValue(null);
            }
        });
        return productPriceData;
    }

    public void deleteProductPrice(int productPriceId){
        productPriceApi.deleteProductPrice(productPriceId);
    }
}
