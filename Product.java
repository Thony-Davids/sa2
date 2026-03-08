package com.example.shoppingapp;

public class Product {
    private String name;
    private double price;
    private String imageUriString;

    public Product(String name, double price, String imageUriString){
        this.name = name;
        this.price = price;
        this.imageUriString = imageUriString;
    }

    public String getName(){return name;}
    public double getPrice(){return price;}
    public String getImageUriString(){return imageUriString;}

}
