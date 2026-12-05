package com.example.demo2;

public class petDataBase {
    private String petId;
    private String breed;
    private String sex;
    private int age;
    private double price;


    public petDataBase(String petId, String breed, String sex, int age, double price){
        this.petId = petId;
        this.breed = breed;
        this.age = age;
        this.sex = sex;
        this.price = price;
    }
    public String getPetId(){
        return petId;
    }
    public String getBreed(){
        return breed;
    }

    public int getAge(){
        return age;
    }
    public String getSex(){
        return sex;
    }
    public double getPrice(){
        return price;
    }
}
