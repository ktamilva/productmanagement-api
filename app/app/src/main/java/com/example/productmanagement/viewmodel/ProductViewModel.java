package com.example.productmanagement.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.productmanagement.datamodel.AppResponse;
import com.example.productmanagement.datamodel.Product;
import com.example.productmanagement.repository.ProductRepository;

import java.util.List;

public class ProductViewModel extends ViewModel {
    //private MutableLiveData<List<Product>> mutableLiveData;
    private ProductRepository productRepository;

    public void init(){
//        if (mutableLiveData != null){
//            return;
//        }
        productRepository = ProductRepository.getInstance();
    }

    public LiveData<List<Product>> getProductList() {
        return productRepository.getProductList();
    }

    public LiveData<Product> get(int productID){
        return productRepository.getProduct(productID);
    }

    public LiveData<Product> insertProduct(Product product){
        return productRepository.insertProduct(product);
    }

    public LiveData<Product> updateProduct(Product product){
        return productRepository.updateProduct(product);
    }

    public LiveData<AppResponse> deleteProduct(int productId){
        return productRepository.deleteProduct(productId);
    }
}
