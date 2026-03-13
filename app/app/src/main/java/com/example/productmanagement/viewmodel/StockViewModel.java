package com.example.productmanagement.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.productmanagement.datamodel.CustomProductStock;
import com.example.productmanagement.datamodel.Stock;
import com.example.productmanagement.datamodel.StockNotification;
import com.example.productmanagement.repository.StockRepository;

import java.util.List;

public class StockViewModel extends ViewModel {
    private StockRepository stockRepository;

    public void init(){
        stockRepository = StockRepository.getInstance();
    }

    public LiveData<List<Stock>> getStockList() {
        return stockRepository.getStockList();
    }

    public LiveData<List<CustomProductStock>> getAllProductsWithStock(int warehouseId) {
        return stockRepository.getAllProductsWithStock(warehouseId);
    }

    public LiveData<Stock> get(int productID,int warehouseID){
        return stockRepository.getStock(productID,warehouseID);
    }

    public LiveData<Stock> insertStock(Stock stock){
        return stockRepository.insertStock(stock);
    }

    public LiveData<Stock> updateStock(Stock stock){
        return  stockRepository.updateStock(stock);
    }

    public LiveData<Stock> reduceStock(Stock stock){
        return  stockRepository.reduceStock(stock);
    }

    public void deleteStock(int stockId){
        stockRepository.deleteStock(stockId);
    }

    public LiveData<List<StockNotification>> getNotificationList() {
        return stockRepository.getNotificationList();
    }
}
