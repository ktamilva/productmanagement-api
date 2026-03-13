package com.example.productmanagement.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.productmanagement.datamodel.AppResponse;
import com.example.productmanagement.datamodel.InventoryHistory;
import com.example.productmanagement.datamodel.InventoryNotification;
import com.example.productmanagement.repository.InventoryHistoryRepository;

import java.util.List;

public class InventoryHistoryViewModel extends ViewModel {
    private MutableLiveData<List<InventoryHistory>> mutableLiveData;
    private InventoryHistoryRepository inventoryHistoryRepository;

    public void init(){
        if (mutableLiveData != null){
            return;
        }
        inventoryHistoryRepository = InventoryHistoryRepository.getInstance();
        mutableLiveData = inventoryHistoryRepository.getInventoryHistoryList();

    }

    public LiveData<List<InventoryHistory>> getInventoryHistoryList() {
        return mutableLiveData;
    }

    public LiveData<InventoryHistory> get(int inventoryHistoryID){
        return inventoryHistoryRepository.getInventoryHistory(inventoryHistoryID);
    }

    public LiveData<InventoryHistory> insertInventoryHistory(InventoryHistory inventoryHistory){
        return inventoryHistoryRepository.insertInventoryHistory(inventoryHistory);
    }

    public LiveData<InventoryHistory> updateInventoryHistory(InventoryHistory inventoryHistory){
        return inventoryHistoryRepository.updateInventoryHistory(inventoryHistory);
    }

    public LiveData<AppResponse> notifyAdmin(InventoryNotification inventoryNotification){
        return inventoryHistoryRepository.notifyAdmin(inventoryNotification);
    }

    public void deleteInventoryHistory(int inventoryHistoryId){
        inventoryHistoryRepository.deleteInventoryHistory(inventoryHistoryId);
    }
}
