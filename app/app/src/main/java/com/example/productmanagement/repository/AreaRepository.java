package com.example.productmanagement.repository;

import androidx.lifecycle.MutableLiveData;

import com.example.productmanagement.application.ProductManagementApplication;
import com.example.productmanagement.datamodel.Area;
import com.example.productmanagement.service.AreaApi;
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

public class AreaRepository {
    private static AreaRepository areaRepository;

    public static AreaRepository getInstance(){
        if (areaRepository == null){
            areaRepository = new AreaRepository();
        }
        return areaRepository;
    }

    private AreaApi areaApi;

    public AreaRepository(){
        areaApi = RetrofitService.createService(AreaApi.class);
    }

    public MutableLiveData<List<Area>> getAreaList(){
        final MutableLiveData<List<Area>> areaListData = new MutableLiveData<>();
        Call<JsonArray> _getArealist=areaApi.getAreaList();
        _getArealist.enqueue(new Callback<JsonArray>() {
            @Override
            public void onResponse(Call<JsonArray> call,
                                   Response<JsonArray> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    List<Area> areaResponse = Arrays.asList(new Gson().fromJson(response.body().toString(), Area[].class));

                    areaListData.setValue(areaResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonArray> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                areaListData.setValue(null);
            }
        });
        return areaListData;
    }

    public MutableLiveData<Area> getArea(int areaID){
        final MutableLiveData<Area> areaData = new MutableLiveData<>();
        Call<JsonObject> _getArea=areaApi.getArea(areaID);
        _getArea.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call,
                                   Response<JsonObject> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    Area areaResponse = new Gson().fromJson(response.body().toString(), Area.class);

                    areaData.setValue(areaResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                areaData.setValue(null);
            }
        });
        return areaData;
    }

    public void insertArea(Area area){
        areaApi.insertArea(new Gson().fromJson(area.toString(), JsonObject.class));
    }

    public void updateArea(Area area){
        areaApi.updateArea(new Gson().fromJson(area.toString(), JsonObject.class));
    }

    public void deleteArea(int areaId){
        areaApi.deleteArea(areaId);
    }
}
