package com.example.productmanagement.datamodel;

import com.google.gson.GsonBuilder;

public class AppResponse {


    public String status;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String message;

    @Override
    public String toString() {
        return new GsonBuilder().create().toJson(this, AppResponse.class);
    }
}
