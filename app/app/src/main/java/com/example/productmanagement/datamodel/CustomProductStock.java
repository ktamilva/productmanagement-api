package com.example.productmanagement.datamodel;

import com.google.gson.GsonBuilder;

public class CustomProductStock {
    public int id;

    public String productName;

    public String brandName;

    public String colorName;

    public String productDetails;

    public String productId;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getBrandName() {
        return brandName;
    }

    public void setBrandName(String brandName) {
        this.brandName = brandName;
    }

    public String getColorName() {
        return colorName;
    }

    public void setColorName(String colorName) {
        this.colorName = colorName;
    }

    public String getProductDetails() {
        return productDetails;
    }

    public void setProductDetails(String productDetails) {
        this.productDetails = productDetails;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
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
        return new GsonBuilder().create().toJson(this, CustomProductStock.class);
    }
}
