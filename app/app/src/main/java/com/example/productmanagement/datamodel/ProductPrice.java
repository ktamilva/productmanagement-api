package com.example.productmanagement.datamodel;

import com.google.gson.GsonBuilder;

public class ProductPrice {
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

    public int id;

    public int productId;

    public int warehouseId;

    public String range;

    public Double getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(Double productPrice) {
        this.productPrice = productPrice;
    }

    public Double productPrice;

    public Double getDiscount() {
        return discount;
    }

    public void setDiscount(Double discount) {
        this.discount = discount;
    }

    public Double discount;

    public Double getStandardPrice() {
        return standardPrice;
    }

    public void setStandardPrice(Double standardPrice) {
        this.standardPrice = standardPrice;
    }

    public Double standardPrice;

    public String getRange(){
        return this.range;
    }
    public void setRange(String range){
        this.range=range;
    }

    @Override
    public String toString() {
        return new GsonBuilder().create().toJson(this, ProductPrice.class);
    }
}
