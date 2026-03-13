package com.example.productmanagement.repository;

import androidx.lifecycle.MutableLiveData;

import com.example.productmanagement.application.ProductManagementApplication;
import com.example.productmanagement.datamodel.AppResponse;
import com.example.productmanagement.datamodel.Client;
import com.example.productmanagement.datamodel.Client;
import com.example.productmanagement.service.ClientApi;
import com.example.productmanagement.service.ClientApi;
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

public class ClientRepository {
    private static ClientRepository clientRepository;

    public static ClientRepository getInstance(){
        if (clientRepository == null){
            clientRepository = new ClientRepository();
        }
        return clientRepository;
    }

    private ClientApi clientApi;

    public ClientRepository(){
        clientApi = RetrofitService.createService(ClientApi.class);
    }

    public MutableLiveData<List<Client>> getClientList(){
        final MutableLiveData<List<Client>> clientListData = new MutableLiveData<>();
        Call<JsonArray> _getClientlist=clientApi.getClientList();
        _getClientlist.enqueue(new Callback<JsonArray>() {
            @Override
            public void onResponse(Call<JsonArray> call,
                                   Response<JsonArray> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    List<Client> clientResponse = Arrays.asList(new Gson().fromJson(response.body().toString(), Client[].class));

                    clientListData.setValue(clientResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonArray> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                clientListData.setValue(null);
            }
        });
        return clientListData;
    }

    public MutableLiveData<Client> getClient(int clientID){
        final MutableLiveData<Client> clientData = new MutableLiveData<>();
        Call<JsonObject> _getClient=clientApi.getClient(clientID);
        _getClient.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call,
                                   Response<JsonObject> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    Client clientResponse = new Gson().fromJson(response.body().toString(), Client.class);

                    clientData.setValue(clientResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                clientData.setValue(null);
            }
        });
        return clientData;
    }

    public MutableLiveData<Client> insertClient(Client client){
        final MutableLiveData<Client> clientData = new MutableLiveData<>();
        Call<JsonObject> _getClient=clientApi.insertClient(new Gson().fromJson(client.toString(), JsonObject.class));
        _getClient.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call,
                                   Response<JsonObject> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    Client clientResponse = new Gson().fromJson(response.body().toString(), Client.class);

                    clientData.setValue(clientResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                clientData.setValue(null);
            }
        });
        return clientData;
    }

    public MutableLiveData<Client> updateClient(Client client){
        final MutableLiveData<Client> clientData = new MutableLiveData<>();
        Call<JsonObject> _getClient=clientApi.updateClient(new Gson().fromJson(client.toString(), JsonObject.class));
        _getClient.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call,
                                   Response<JsonObject> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    Client clientResponse = new Gson().fromJson(response.body().toString(), Client.class);

                    clientData.setValue(clientResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                clientData.setValue(null);
            }
        });
        return clientData;
    }

    public MutableLiveData<AppResponse> deleteClient(int clientId){
        Client client=new Client();
        client.setId(clientId);
        final MutableLiveData<AppResponse> clientData = new MutableLiveData<>();
        Call<JsonObject> _getClient=clientApi.deleteClient(new Gson().fromJson(client.toString(), JsonObject.class));
        _getClient.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call,
                                   Response<JsonObject> response) {
                if (response.isSuccessful()){
                    AppResponse clientResponse = new Gson().fromJson(response.body().toString(), AppResponse.class);
                    clientData.setValue(clientResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                clientData.setValue(null);
            }
        });
        return clientData;
    }
}
