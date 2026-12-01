package com.example.Enterprise.Assest.Manangement.API;

public class ComputerAsset {
    private int assetId;
    private String model;
    private double purchasePrice;
    private int ageInYears;
    private int repairCount;
    private double totalRepairCost;
    private boolean assigned;

    ComputerAsset(int assetId, String model, double purchasePrice, int ageInYears, int repairCount, double totalRepairCost, boolean assigned){
        this.assetId = assetId;
        this.model = model;
        setPurchasePrice(purchasePrice);
        setAgeInYears(ageInYears);
        setRepairCount(repairCount);
        setTotalRepairCost(totalRepairCost);
        this.assetId = assetId;
    }

    public int getAssetId() {
        return assetId;
    }

    public String getModel() {
        return model;
    }

    public double getPurchaseItem() {
        return purchasePrice;
    }

    public int getAgeInYears() {
        return ageInYears;
    }

    public int getRepairCount() {
        return repairCount;
    }

    public double getTotalRepairCost() {
        return totalRepairCost;
    }

    public boolean isAssigned() {
        return assigned;
    }

    public void setPurchasePrice(double purchasePrice){
        if (purchasePrice >= 0){
            this.purchasePrice = purchasePrice;
        } else {
            System.out.println("Invalid price");
        }
    }

    public void setAgeInYears(int ageInYears){
        if (ageInYears >= 0){
            this.purchasePrice = purchasePrice;
        } else {
            System.out.println("Invalid Age");
        }
    }

    public void setRepairCount(int repairCount){
        if (repairCount >= 0){
            this.repairCount = repairCount;
        } else {
            System.out.println("Invalid repair count");
        }
    }

    public void setTotalRepairCost(double totalRepairCost){
        if (totalRepairCost >= 0){
            this.totalRepairCost = totalRepairCost;
        } else{
            System.out.println("Invalid repair cost");
        }
    }


}

