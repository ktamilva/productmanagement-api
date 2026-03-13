package com.example.productmanagement.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.productmanagement.datamodel.AppResponse;
import com.example.productmanagement.datamodel.CustomOrderHistory;
import com.example.productmanagement.datamodel.OrderHistory;
import com.example.productmanagement.repository.OrderHistoryRepository;

import java.util.List;

public class OrderHistoryViewModel extends ViewModel {
    private OrderHistoryRepository orderHistoryRepository;

    public void init(){
        orderHistoryRepository = OrderHistoryRepository.getInstance();
    }

    public LiveData<List<CustomOrderHistory>> getOrderHistoryList() {
        return orderHistoryRepository.getOrderHistoryList();
    }

    public LiveData<OrderHistory> get(int orderHistoryID){
        return orderHistoryRepository.getOrderHistory(orderHistoryID);
    }

    public LiveData<OrderHistory> insertOrderHistory(OrderHistory orderHistory){
        return orderHistoryRepository.insertOrderHistory(orderHistory);
    }

    public LiveData<OrderHistory> updateOrderHistory(OrderHistory orderHistory){
        return orderHistoryRepository.updateOrderHistory(orderHistory);
    }

    public void deleteOrderHistory(int orderHistoryId){
        orderHistoryRepository.deleteOrderHistory(orderHistoryId);
    }

    public LiveData<AppResponse> sendOrderToAdmin(CustomOrderHistory orderHistory){
        return orderHistoryRepository.sendOrderToAdmin(orderHistory);
    }

}
