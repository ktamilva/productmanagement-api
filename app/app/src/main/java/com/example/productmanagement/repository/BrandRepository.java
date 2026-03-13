package com.example.productmanagement.repository;

import androidx.lifecycle.MutableLiveData;

import com.example.productmanagement.application.ProductManagementApplication;
import com.example.productmanagement.datamodel.Brand;
import com.example.productmanagement.service.BrandApi;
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

public class BrandRepository {
    private static BrandRepository brandRepository;

    public static BrandRepository getInstance(){
        if (brandRepository == null){
            brandRepository = new BrandRepository();
        }
        return brandRepository;
    }

    private BrandApi brandApi;

    public BrandRepository(){
        brandApi = RetrofitService.createService(BrandApi.class);
    }

    public MutableLiveData<List<Brand>> getBrandList(){
        final MutableLiveData<List<Brand>> brandListData = new MutableLiveData<>();
        Call<JsonArray> _getBrandlist=brandApi.getBrandList();
        _getBrandlist.enqueue(new Callback<JsonArray>() {
            @Override
            public void onResponse(Call<JsonArray> call,
                                   Response<JsonArray> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    List<Brand> brandResponse = Arrays.asList(new Gson().fromJson(response.body().toString(), Brand[].class));

                    brandListData.setValue(brandResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonArray> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                brandListData.setValue(null);
            }
        });
        return brandListData;
    }

    public MutableLiveData<Brand> getBrand(int brandID){
        final MutableLiveData<Brand> brandData = new MutableLiveData<>();
        Call<JsonObject> _getBrand=brandApi.getBrand(brandID);
        _getBrand.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call,
                                   Response<JsonObject> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    Brand brandResponse = new Gson().fromJson(response.body().toString(), Brand.class);

                    brandData.setValue(brandResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                brandData.setValue(null);
            }
        });
        return brandData;
    }

    public void insertBrand(Brand brand){
        brandApi.insertBrand(new Gson().fromJson(brand.toString(), JsonObject.class));
    }

    public void updateBrand(Brand brand){
        brandApi.updateBrand(new Gson().fromJson(brand.toString(), JsonObject.class));
    }

    public void deleteBrand(int brandId){
        brandApi.deleteBrand(brandId);
    }
}
