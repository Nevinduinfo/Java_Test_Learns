package com.example.Products_Base_for_SETTERS_UNDERSTAND;

public class Router {
    private int routerId;
    private String model;
    private String ipAddress;
    private double price;
    private boolean online;

    //Constructors
    public Router(){}

    public Router(int routerId, String model, String ipAddress, double price, boolean online){
        this.routerId = routerId;
        this.model = model;
        this.ipAddress = ipAddress;
        this.price = price;
        this.online = online;
    }

    //GETTERS
    public int getRouterId(){
        return routerId;
    }
    public String getModel(){
        return model;
    }
    public String getIpAddress(){
        return ipAddress;
    }
    public double getPrice(){
        return price;
    }
    public boolean isOnline(){
        return online;
    }

    //SETTERS
    public void setRouterId(int routerId){
        this.routerId = routerId;
    }
    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }
    public void setModel(String model) {
        this.model = model;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public void setOnline(boolean online) {
        this.online = online;
    }
}
