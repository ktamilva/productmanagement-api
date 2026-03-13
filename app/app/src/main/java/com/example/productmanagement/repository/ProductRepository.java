package com.example.productmanagement.repository;

import androidx.lifecycle.MutableLiveData;

import com.example.productmanagement.application.ProductManagementApplication;
import com.example.productmanagement.datamodel.AppResponse;
import com.example.productmanagement.datamodel.Product;
import com.example.productmanagement.service.ProductApi;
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

public class ProductRepository {
    private static ProductRepository productRepository;

    public static ProductRepository getInstance(){
        if (productRepository == null){
            productRepository = new ProductRepository();
        }
        return productRepository;
    }

    private ProductApi productApi;

    public ProductRepository(){
        productApi = RetrofitService.createService(ProductApi.class);
    }

    public MutableLiveData<List<Product>> getProductList(){
        final MutableLiveData<List<Product>> productListData = new MutableLiveData<>();
        Call<JsonArray> _getProductlist=productApi.getProductList();
        _getProductlist.enqueue(new Callback<JsonArray>() {
            @Override
            public void onResponse(Call<JsonArray> call,
                                   Response<JsonArray> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    List<Product> productResponse = Arrays.asList(new Gson().fromJson(response.body().toString(), Product[].class));

                    productListData.setValue(productResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonArray> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                productListData.setValue(null);
            }
        });
        return productListData;
    }

    public MutableLiveData<Product> getProduct(int productID){
        final MutableLiveData<Product> productData = new MutableLiveData<>();
        Call<JsonObject> _getProduct=productApi.getProduct(productID);
        _getProduct.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call,
                                   Response<JsonObject> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    Product productResponse = new Gson().fromJson(response.body().toString(), Product.class);

                    productData.setValue(productResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                productData.setValue(null);
            }
        });
        return productData;
    }

    public MutableLiveData<Product> insertProduct(Product product){
        final MutableLiveData<Product> productData = new MutableLiveData<>();
        Call<JsonObject> _getProduct=productApi.insertProduct(new Gson().fromJson(product.toString(), JsonObject.class));
        _getProduct.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call,
                                   Response<JsonObject> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    Product productResponse = new Gson().fromJson(response.body().toString(), Product.class);

                    productData.setValue(productResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                productData.setValue(null);
            }
        });
        return productData;
    }

    public MutableLiveData<Product> updateProduct(Product product){
        final MutableLiveData<Product> productData = new MutableLiveData<>();
        Call<JsonObject> _getProduct=productApi.updateProduct(new Gson().fromJson(product.toString(), JsonObject.class));
        _getProduct.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call,
                                   Response<JsonObject> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    Product productResponse = new Gson().fromJson(response.body().toString(), Product.class);

                    productData.setValue(productResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                productData.setValue(null);
            }
        });
        return productData;
    }

    public MutableLiveData<AppResponse> deleteProduct(int productId){
        Product product=new Product();
        product.setId(productId);
        final MutableLiveData<AppResponse> productData = new MutableLiveData<>();
        Call<JsonObject> _getProduct=productApi.deleteProduct(new Gson().fromJson(product.toString(), JsonObject.class));
        _getProduct.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call,
                                   Response<JsonObject> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    AppResponse productResponse = new Gson().fromJson(response.body().toString(), AppResponse.class);

                    productData.setValue(productResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                productData.setValue(null);
            }
        });
        return productData;
    }
}
