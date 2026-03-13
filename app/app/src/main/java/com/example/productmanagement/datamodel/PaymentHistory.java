package com.example.productmanagement.datamodel;

import com.google.gson.GsonBuilder;

public class PaymentHistory {
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getClientId() {
        return clientId;
    }

    public void setClientId(int clientId) {
        this.clientId = clientId;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public void setAmountPaid(double amountPaid) {
        this.amountPaid = amountPaid;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    public String getReferenceNumber() {
        return referenceNumber;
    }

    public void setReferenceNumber(String referenceNumber) {
        this.referenceNumber = referenceNumber;
    }

    public int getPaymentCollectedBy() {
        return paymentCollectedBy;
    }

    public void setPaymentCollectedBy(int paymentCollectedBy) {
        this.paymentCollectedBy = paymentCollectedBy;
    }

    public int id;

    public int clientId;

    public double amountPaid;

    public String paymentMode;

    public String referenceNumber;

    public int paymentCollectedBy;

    @Override
    public String toString() {
        return new GsonBuilder().create().toJson(this, PaymentHistory.class);
    }
}
