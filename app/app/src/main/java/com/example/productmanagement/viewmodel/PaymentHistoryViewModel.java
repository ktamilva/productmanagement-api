package com.example.productmanagement.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.productmanagement.datamodel.PaymentHistory;
import com.example.productmanagement.repository.PaymentHistoryRepository;

import java.util.List;

public class PaymentHistoryViewModel extends ViewModel {
    private MutableLiveData<List<PaymentHistory>> mutableLiveData;
    private PaymentHistoryRepository paymentHistoryRepository;

    public void init(){
        if (mutableLiveData != null){
            return;
        }
        paymentHistoryRepository = PaymentHistoryRepository.getInstance();
        mutableLiveData = paymentHistoryRepository.getPaymentHistoryList();

    }

    public LiveData<List<PaymentHistory>> getPaymentHistoryList() {
        return mutableLiveData;
    }

    public LiveData<PaymentHistory> get(int paymentHistoryID){
        return paymentHistoryRepository.getPaymentHistory(paymentHistoryID);
    }

    public LiveData<PaymentHistory> insertPaymentHistory(PaymentHistory paymentHistory){
        return paymentHistoryRepository.insertPaymentHistory(paymentHistory);
    }

    public void updatePaymentHistory(PaymentHistory paymentHistory){
        paymentHistoryRepository.updatePaymentHistory(paymentHistory);
    }

    public void deletePaymentHistory(int paymentHistoryId){
        paymentHistoryRepository.deletePaymentHistory(paymentHistoryId);
    }
}
