package com.example.productmanagement.datamodel;

import com.google.gson.GsonBuilder;

public class InventoryHistory {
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

    public int getIncomingStock() {
        return incomingStock;
    }

    public void setIncomingStock(int incomingStock) {
        this.incomingStock = incomingStock;
    }

    public String getIncomingStockDate() {
        return incomingStockDate;
    }

    public void setIncomingStockDate(String incomingStockDate) {
        this.incomingStockDate = incomingStockDate;
    }

    public int id;

    public int productId;

    public int incomingStock;

    public String incomingStockDate;

    public int warehouseId;

    public int getWarehouseId() {
        return warehouseId;
    }

    public void setWarehouseId(int warehouseId) {
        this.warehouseId = warehouseId;
    }

    public int getOutgoingStock() {
        return outgoingStock;
    }

    public void setOutgoingStock(int outgoingStock) {
        this.outgoingStock = outgoingStock;
    }

    public int outgoingStock;

    @Override
    public String toString() {
        return new GsonBuilder().create().toJson(this, InventoryHistory.class);
    }
}
