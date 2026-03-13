package com.example.productmanagement.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.productmanagement.datamodel.Area;
import com.example.productmanagement.repository.AreaRepository;

import java.util.List;

public class AreaViewModel extends ViewModel {
    private MutableLiveData<List<Area>> mutableLiveData;
    private AreaRepository areaRepository;

    public void init(){
        if (mutableLiveData != null){
            return;
        }
        areaRepository = AreaRepository.getInstance();
        mutableLiveData = areaRepository.getAreaList();

    }

    public LiveData<List<Area>> getAreaList() {
        return mutableLiveData;
    }

    public LiveData<Area> get(int areaID){
        return areaRepository.getArea(areaID);
    }

    public void insertArea(Area area){
        areaRepository.insertArea(area);
    }

    public void updateArea(Area area){
        areaRepository.updateArea(area);
    }

    public void deleteArea(int areaId){
        areaRepository.deleteArea(areaId);
    }
}
