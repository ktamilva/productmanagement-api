package com.example.productmanagement.datamodel;

public class Area {
    public int id;

    public String name;

    public int isActive;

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

    public int getIsActive(){
        return this.isActive;
    }
    public void setIsActive(int isActive){
        this.isActive=isActive;
    }
}
