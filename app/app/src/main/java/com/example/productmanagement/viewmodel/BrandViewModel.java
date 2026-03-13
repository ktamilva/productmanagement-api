package com.example.productmanagement.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.productmanagement.datamodel.Brand;
import com.example.productmanagement.repository.BrandRepository;

import java.util.List;

public class BrandViewModel extends ViewModel {
    private MutableLiveData<List<Brand>> mutableLiveData;
    private BrandRepository brandRepository;

    public void init(){
        if (mutableLiveData != null){
            return;
        }
        brandRepository = BrandRepository.getInstance();
        mutableLiveData = brandRepository.getBrandList();

    }

    public LiveData<List<Brand>> getBrandList() {
        return mutableLiveData;
    }

    public LiveData<Brand> get(int brandID){
        return brandRepository.getBrand(brandID);
    }

    public void insertBrand(Brand brand){
        brandRepository.insertBrand(brand);
    }

    public void updateBrand(Brand brand){
        brandRepository.updateBrand(brand);
    }

    public void deleteBrand(int brandId){
        brandRepository.deleteBrand(brandId);
    }
}
