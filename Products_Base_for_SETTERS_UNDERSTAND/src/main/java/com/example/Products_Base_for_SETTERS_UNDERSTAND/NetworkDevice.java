package com.example.Products_Base_for_SETTERS_UNDERSTAND;

public class NetworkDevice {
    private int deviceId;
    private String model;
    private String deviceType;
    private String ipAddress;
    private boolean online;

    //Constructors
    public NetworkDevice(){}
    public NetworkDevice(int deviceId, String model, String deviceType, String ipAddress, boolean online) {
        this.deviceId = deviceId;
        this.model = model;
        this.deviceType = deviceType;
        this.ipAddress = ipAddress;
        this.online = online;
    }

    public int getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(int deviceId) {
        this.deviceId = deviceId;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getDeviceType() {
        return deviceType;
    }

    public void setDeviceType(String deviceType) {
        this.deviceType = deviceType;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public boolean isOnline() {
        return online;
    }

    public void setOnline(boolean online) {
        this.online = online;
    }
}
