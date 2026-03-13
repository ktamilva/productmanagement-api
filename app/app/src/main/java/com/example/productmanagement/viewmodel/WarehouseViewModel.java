package com.example.productmanagement.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.productmanagement.datamodel.Warehouse;
import com.example.productmanagement.repository.WarehouseRepository;

import java.util.List;

public class WarehouseViewModel extends ViewModel {
    private WarehouseRepository warehouseRepository;

    public void init(){
        warehouseRepository = WarehouseRepository.getInstance();

    }

    public LiveData<List<Warehouse>> getWarehouseList() {
        return warehouseRepository.getWarehouseList();
    }

    public LiveData<Warehouse> get(int warehouseID){
        return warehouseRepository.getWarehouse(warehouseID);
    }

    public void insertWarehouse(Warehouse warehouse){
        warehouseRepository.insertWarehouse(warehouse);
    }

    public void updateWarehouse(Warehouse warehouse){
        warehouseRepository.updateWarehouse(warehouse);
    }

    public void deleteWarehouse(int warehouseId){
        warehouseRepository.deleteWarehouse(warehouseId);
    }
}
