package com.example.equipment;

import java.security.SecureRandom;

public class EquipmentItem {
    private long id;
    private String name;
    private double replacement;
    private boolean available;

    public EquipmentItem(long id, String name, double replacement, boolean available){
        this.id = id;
        this.name = name;
        this.replacement = replacement;
        this.available = available;
    }

    public long getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public double getReplacement(){
        return replacement;
    }
    public boolean isAvailable(){
        return available;
    }
}
