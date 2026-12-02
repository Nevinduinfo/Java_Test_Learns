package com.example.Products_Base_for_SETTERS_UNDERSTAND;

public class Product {
    private Long id;
    private String name;
    private double price;

    //No-argument Constructor
    public Product(){}
    //Full Constructor
    public Product(Long id, String name, double price){
        this.id = id;
        this.name = name;
        this.price = price;
    }

    //GETTERS
    public Long getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public double getPrice(){
        return price;
    }

    //SETTERS
    public void setId(Long id){
        this.id = id;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setPrice(double price){
        this.price = price;
    }
}
