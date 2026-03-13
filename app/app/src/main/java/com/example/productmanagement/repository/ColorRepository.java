package com.example.productmanagement.repository;

import androidx.lifecycle.MutableLiveData;

import com.example.productmanagement.application.ProductManagementApplication;
import com.example.productmanagement.datamodel.Color;
import com.example.productmanagement.service.ColorApi;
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

public class ColorRepository {
    private static ColorRepository colorRepository;

    public static ColorRepository getInstance(){
        if (colorRepository == null){
            colorRepository = new ColorRepository();
        }
        return colorRepository;
    }

    private ColorApi colorApi;

    public ColorRepository(){
        colorApi = RetrofitService.createService(ColorApi.class);
    }

    public MutableLiveData<List<Color>> getColorList(){
        final MutableLiveData<List<Color>> colorListData = new MutableLiveData<>();
        Call<JsonArray> _getColorlist=colorApi.getColorList();
        _getColorlist.enqueue(new Callback<JsonArray>() {
            @Override
            public void onResponse(Call<JsonArray> call,
                                   Response<JsonArray> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    List<Color> colorResponse = Arrays.asList(new Gson().fromJson(response.body().toString(), Color[].class));

                    colorListData.setValue(colorResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonArray> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                colorListData.setValue(null);
            }
        });
        return colorListData;
    }

    public MutableLiveData<Color> getColor(int colorID){
        final MutableLiveData<Color> colorData = new MutableLiveData<>();
        Call<JsonObject> _getColor=colorApi.getColor(colorID);
        _getColor.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call,
                                   Response<JsonObject> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    Color colorResponse = new Gson().fromJson(response.body().toString(), Color.class);

                    colorData.setValue(colorResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                colorData.setValue(null);
            }
        });
        return colorData;
    }

    public void insertColor(Color color){
        colorApi.insertColor(new Gson().fromJson(color.toString(), JsonObject.class));
    }

    public void updateColor(Color color){
        colorApi.updateColor(new Gson().fromJson(color.toString(), JsonObject.class));
    }

    public void deleteColor(int colorId){
        colorApi.deleteColor(colorId);
    }
}
