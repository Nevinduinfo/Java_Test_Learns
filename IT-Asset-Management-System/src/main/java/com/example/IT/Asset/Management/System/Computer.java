package com.example.IT.Asset.Management.System;

public class Computer {
    private int assetId;
    private String band;
    private String model;
    private int ram;
    private double price;
    private boolean working;

    public Computer(){}
    public Computer(int assetId,String band,String model, int ram, double price, boolean working){
        this.assetId = assetId;
        this.band = band;
        this.model = model;
        this.price = price;
        this.ram = ram;
        this.working = working;
    }

    public int getAssetId() {
        return assetId;
    }

    public void setAssetId(int assetId) {
        this.assetId = assetId;
    }

    public String getBand() {
        return band;
    }

    public void setBand(String band) {
        this.band = band;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getRam() {
        return ram;
    }

    public void setRam(int ram) {
        this.ram = ram;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isWorking() {
        return working;
    }

    public void setWorking(boolean working) {
        this.working = working;
    }
}
