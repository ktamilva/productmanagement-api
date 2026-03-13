package com.example.productmanagement.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.productmanagement.datamodel.ProductStock;
import com.example.productmanagement.repository.ProductStockRepository;

import java.util.List;

public class ProductStockViewModel extends ViewModel {
    private MutableLiveData<List<ProductStock>> mutableLiveData;
    private ProductStockRepository productStockRepository;

    public void init(){
        if (mutableLiveData != null){
            return;
        }
        productStockRepository = ProductStockRepository.getInstance();
        mutableLiveData = productStockRepository.getProductStockList();

    }

    public LiveData<List<ProductStock>> getProductStockList() {
        return mutableLiveData;
    }

    public LiveData<ProductStock> get(int productStockID){
        return productStockRepository.getProductStock(productStockID);
    }

    public void insertProductStock(ProductStock productStock){
        productStockRepository.insertProductStock(productStock);
    }

    public void updateProductStock(ProductStock productStock){
        productStockRepository.updateProductStock(productStock);
    }

    public void deleteProductStock(int productStockId){
        productStockRepository.deleteProductStock(productStockId);
    }
}
