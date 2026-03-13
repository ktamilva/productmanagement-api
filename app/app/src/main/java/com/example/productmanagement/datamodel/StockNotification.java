package com.example.productmanagement.datamodel;

import com.google.gson.GsonBuilder;

public class StockNotification {

    public String productName;

    public String warehouseName;

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getWarehouseName() {
        return warehouseName;
    }

    public void setWarehouseName(String warehouseName) {
        this.warehouseName = warehouseName;
    }

    public int getRemainingStockQuantity() {
        return remainingStockQuantity;
    }

    public void setRemainingStockQuantity(int remainingStockQuantity) {
        this.remainingStockQuantity = remainingStockQuantity;
    }

    public int remainingStockQuantity;



    @Override
    public String toString() {
        return new GsonBuilder().create().toJson(this, StockNotification.class);
    }
}
