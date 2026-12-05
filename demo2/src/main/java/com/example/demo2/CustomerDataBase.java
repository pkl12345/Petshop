package com.example.demo2;
import java.sql.Date;

public class CustomerDataBase {

    private int customerid;
    private int petid;
    private String breed;
    private String sex;
    private int age;
    private int quantify;
    private double price;
    private Date date;

    public CustomerDataBase(int customerid, int petid, String breed, String sex, int age, int quantify, double price, Date date) {
        this.customerid = customerid;
        this.petid = petid;
        this.breed = breed;
        this.sex = sex;
        this.age = age;
        this.quantify = quantify;
        this.price = price;
        this.date = date;
    }
   public int getCustomerid() {
        return customerid;
    }
    public int getPetid() {
        return petid;
    }
    public String getBreed(){
        return breed;
    }
    public String getSex(){
        return sex;
    }

    public int getAge(){
        return age;
    }
    public int getQuantify(){
        return quantify;
    }
    public Double getPrice(){
        return price;
    }

    public Date getDate(){
        return date;
    }

}

