package com.jakkarin.temp.models;

public class UserModel {
    //name,email
    private String id;
    private String name;
    private String email;

    public UserModel(){
        
    }

    public UserModel(String name,String email){
        this.id = String.valueOf(System.currentTimeMillis());//simple ID
        this.name = name;
        this.email = email;
    }
    public UserModel(String id,String name,String email){
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public String getId(){
        return id;
    }

    public void setId(String id){
        this.id = id;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getEmail(){
        return email;
    }

    public void setEmail(String email){
        this.email = email;
    }

    


    
}
