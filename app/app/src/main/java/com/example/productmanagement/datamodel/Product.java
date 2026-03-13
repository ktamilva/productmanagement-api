package com.example.productmanagement.datamodel;

import com.google.gson.GsonBuilder;

public class Product {
    public int id;

    public String name;

    public String details;

    public String productId;

    public int colorId;

    public int brandId;

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public String remarks;

    public int getId(){
        return this.id;
    }
    public void setId(int id){
        this.id=id;
    }

    public String getName(){
        return this.name;
    }
    public void setName(String name){
        this.name=name;
    }

    public String getDetails(){
        return this.details;
    }
    public void setDetails(String details){
        this.details=details;
    }

    public String getProductId(){
        return this.productId;
    }
    public void setProductId(String productId){
        this.productId=productId;
    }

    public int getColorId(){
        return this.colorId;
    }
    public void setColorId(int colorId){
        this.colorId=colorId;
    }

    public int getBrandId(){
        return this.brandId;
    }
    public void setBrandId(int brandId){
        this.brandId=brandId;
    }

    @Override
    public String toString() {
        return new GsonBuilder().create().toJson(this, Product.class);
    }
}
