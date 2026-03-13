package com.example.productmanagement.repository;

import android.widget.Toast;

import androidx.lifecycle.MutableLiveData;

import com.example.productmanagement.application.ProductManagementApplication;
import com.example.productmanagement.datamodel.AppUser;
import com.example.productmanagement.service.AppUserApi;
import com.example.productmanagement.service.RetrofitService;
import com.google.gson.Gson;
import com.google.gson.JsonObject;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AppUserRepository {
    private static AppUserRepository appUserRepository;

    public static AppUserRepository getInstance(){
        if (appUserRepository == null){
            appUserRepository = new AppUserRepository();
        }
        return appUserRepository;
    }

    private AppUserApi appUserApi;

    public AppUserRepository(){
        appUserApi = RetrofitService.createService(AppUserApi.class);
    }

    public MutableLiveData<List<AppUser>> getAppUserList(){
        final MutableLiveData<List<AppUser>> appUserListData = new MutableLiveData<>();
        Call<JsonObject> _getAppUserlist=appUserApi.getAppUserList();
        _getAppUserlist.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call,
                                   Response<JsonObject> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    List<AppUser> appUserResponse = Arrays.asList(new Gson().fromJson(response.body().toString(), AppUser[].class));

                    appUserListData.setValue(appUserResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                appUserListData.setValue(null);
            }
        });
        return appUserListData;
    }

    public MutableLiveData<AppUser> getAppUser(int appUserID){
        final MutableLiveData<AppUser> appUserData = new MutableLiveData<>();
        Call<JsonObject> _getAppUser=appUserApi.getAppUser(appUserID);
        _getAppUser.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call,
                                   Response<JsonObject> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    AppUser appUserResponse = new Gson().fromJson(response.body().toString(), AppUser.class);

                    appUserData.setValue(appUserResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                appUserData.setValue(null);
            }
        });
        return appUserData;
    }


    public MutableLiveData<AppUser> login(String userName, String password){
        final MutableLiveData<AppUser> appUserData = new MutableLiveData<>();
        AppUser login=new AppUser();
        login.setUserName(userName);
        login.setPassword(password);
        Call<JsonObject> _getAppUser=appUserApi.login(new Gson().fromJson(login.toString(), JsonObject.class));
        _getAppUser.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call,
                                   Response<JsonObject> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    AppUser appUserResponse = new Gson().fromJson(response.body().toString(), AppUser.class);

                    appUserData.setValue(appUserResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                appUserData.setValue(null);
            }
        });
        return appUserData;
    }

    public void insertAppUser(AppUser appUser){
        appUserApi.insertAppUser(new Gson().fromJson(appUser.toString(), JsonObject.class));
    }

    public void updateAppUser(AppUser appUser){
        appUserApi.updateAppUser(new Gson().fromJson(appUser.toString(), JsonObject.class));
    }

    public void deleteAppUser(int appUserId){
        appUserApi.deleteAppUser(appUserId);
    }
}
