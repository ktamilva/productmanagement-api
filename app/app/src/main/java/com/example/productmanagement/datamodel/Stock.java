package com.example.productmanagement.datamodel;

import com.google.gson.GsonBuilder;

public class Stock {
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public int getWarehouseId() {
        return warehouseId;
    }

    public void setWarehouseId(int warehouseId) {
        this.warehouseId = warehouseId;
    }

    public int getRemainingStockQuantity() {
        return remainingStockQuantity;
    }

    public void setRemainingStockQuantity(int remainingStockQuantity) {
        this.remainingStockQuantity = remainingStockQuantity;
    }

    public int id;

    public int productId;

    public int warehouseId;

    public int remainingStockQuantity;

    @Override
    public String toString() {
        return new GsonBuilder().create().toJson(this, Stock.class);
    }
}
