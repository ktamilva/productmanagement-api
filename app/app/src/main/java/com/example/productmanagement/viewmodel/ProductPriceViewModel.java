package com.example.productmanagement.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.productmanagement.datamodel.CustomProductPrice;
import com.example.productmanagement.datamodel.ProductPrice;
import com.example.productmanagement.repository.ProductPriceRepository;

import java.util.List;

public class ProductPriceViewModel extends ViewModel {

    private ProductPriceRepository productPriceRepository;

    public void init(){
        productPriceRepository = ProductPriceRepository.getInstance();
    }

    public LiveData<List<ProductPrice>> getProductPriceList() {
        return productPriceRepository.getProductPriceList();
    }

    public LiveData<ProductPrice> get(int productId,int warehouseId){
        return productPriceRepository.getProductPrice(productId,warehouseId);
    }


    public LiveData<List<CustomProductPrice>> getAllProductsWithPrice(int warehouseId){
        return productPriceRepository.getAllProductsWithPrice(warehouseId);
    }

    public LiveData<ProductPrice> insertProductPrice(ProductPrice productPrice){
       return productPriceRepository.insertProductPrice(productPrice);
    }

    public LiveData<ProductPrice> updateProductPrice(ProductPrice productPrice){
        return productPriceRepository.updateProductPrice(productPrice);
    }

    public void deleteProductPrice(int productPriceId){
        productPriceRepository.deleteProductPrice(productPriceId);
    }
}
