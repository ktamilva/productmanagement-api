package com.example.productmanagement.datamodel;

import com.google.gson.GsonBuilder;

public class Warehouse {
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getIsActive() {
        return isActive;
    }

    public void setIsActive(int isActive) {
        this.isActive = isActive;
    }

    public int id;

    public String name;

    public int isActive;

    @Override
    public String toString() {
        return new GsonBuilder().create().toJson(this, Warehouse.class);
    }

}
