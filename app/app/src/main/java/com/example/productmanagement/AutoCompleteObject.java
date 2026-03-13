package com.example.productmanagement;

public class AutoCompleteObject{

    private String id;
    public String getId(){
        return this.id;
    }
    public void setId(String id){
        this.id=id;
    }

    private String name;
    public String getName(){
        return this.name;
    }
    public void setName(String name){
        this.name=name;
    }

    @Override
    public String toString() {
        return this.name;
    }
}
