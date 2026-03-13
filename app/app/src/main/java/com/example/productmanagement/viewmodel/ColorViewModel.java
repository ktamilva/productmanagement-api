package com.example.productmanagement.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.productmanagement.datamodel.Color;
import com.example.productmanagement.repository.ColorRepository;

import java.util.List;

public class ColorViewModel extends ViewModel {
    private MutableLiveData<List<Color>> mutableLiveData;
    private ColorRepository colorRepository;

    public void init(){
        if (mutableLiveData != null){
            return;
        }
        colorRepository = ColorRepository.getInstance();
        mutableLiveData = colorRepository.getColorList();

    }

    public LiveData<List<Color>> getColorList() {
        return mutableLiveData;
    }

    public LiveData<Color> get(int colorID){
        return colorRepository.getColor(colorID);
    }

    public void insertColor(Color color){
        colorRepository.insertColor(color);
    }

    public void updateColor(Color color){
        colorRepository.updateColor(color);
    }

    public void deleteColor(int colorId){
        colorRepository.deleteColor(colorId);
    }
}
