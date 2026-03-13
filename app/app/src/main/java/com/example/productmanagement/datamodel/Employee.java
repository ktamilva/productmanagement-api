package com.example.productmanagement.datamodel;

import com.google.gson.GsonBuilder;

public class Employee {
    private int id;

    private String name;

    private String address;

    private int areaId;

    private String employeeId;

    private String idProof;

    private String bankDetails;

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

    public String getAddress(){
        return this.address;
    }
    public void setAddress(String address){
        this.address=address;
    }

    public int getAreaId(){
        return this.areaId;
    }
    public void setAreaId(int areaId){
        this.areaId=areaId;
    }

    public String getEmployeeId(){
        return this.employeeId;
    }
    public void setEmployeeId(String employeeId){
        this.employeeId=employeeId;
    }

    public String getIdProof(){
        return this.idProof;
    }
    public void setIdProof(String idProof){
        this.idProof=idProof;
    }

    public String getBankDetails(){
        return this.bankDetails;
    }
    public void setBankDetails(String bankDetails){
        this.bankDetails=bankDetails;
    }

    @Override
    public String toString() {
        return new GsonBuilder().create().toJson(this, Employee.class);
    }
}
