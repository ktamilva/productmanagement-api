package com.example.productmanagement.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.productmanagement.datamodel.AppResponse;
import com.example.productmanagement.datamodel.Client;
import com.example.productmanagement.repository.ClientRepository;

import java.util.List;

public class ClientViewModel extends ViewModel {
    private MutableLiveData<List<Client>> mutableLiveData;
    private ClientRepository clientRepository;

    public void init(){
        if (mutableLiveData != null){
            return;
        }
        clientRepository = ClientRepository.getInstance();
        mutableLiveData = clientRepository.getClientList();

    }

    public LiveData<List<Client>> getClientList() {
        return mutableLiveData;
    }

    public LiveData<Client> get(int clientID){
        return clientRepository.getClient(clientID);
    }

    public LiveData<Client> insertClient(Client client){
        return clientRepository.insertClient(client);
    }

    public LiveData<Client> updateClient(Client client){
        return clientRepository.updateClient(client);
    }

    public LiveData<AppResponse> deleteClient(int clientId){
        return clientRepository.deleteClient(clientId);
    }
}
