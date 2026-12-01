package com.example.IT_MANAGEMENT_SYSTEM_SPRINGBOOT;

public class NetworkSwitch {
    private int assetId;
    private String model;
    private int totalPorts;
    private int usedPorts;
    private double price;
    private boolean operational;

    public NetworkSwitch(int assetId, String model, int totalPorts, int usedPorts, double price, boolean operational){
        this.assetId = assetId;
        this.model = model;
        this.totalPorts = totalPorts;
        this.usedPorts = usedPorts;
        this.price = price;
        this.operational = operational;
    }

    public int getAssetId() {
        return assetId;
    }

    public String getModel() {
        return model;
    }

    public int getTotalPorts() {
        return totalPorts;
    }

    public int getUsedPorts() {
        return usedPorts;
    }

    public double getPrice() {
        return price;
    }

    public boolean isOperational() {
        return operational;
    }

    public void setUsedPorts(int usedPorts){
        if (usedPorts > 0 | usedPorts < totalPorts){
            this.usedPorts = usedPorts;
        } else {
            System.out.println("Invalid port count");
        }
    }

    public void setPrice(double price){
        if (price >= 0){
            this.price = price;
        } else {
            System.out.println("Invalid price");
        }
    }

    public int  calculateFreePorts(){
        return totalPorts - usedPorts;
    }

    public double calculateUtilization(){
        return ((double)usedPorts/totalPorts)*100;
    }

    public boolean isFullyOccupied(){
        return totalPorts == usedPorts;
    }
}
