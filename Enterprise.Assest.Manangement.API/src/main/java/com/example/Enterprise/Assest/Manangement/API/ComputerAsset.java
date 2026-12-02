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

    //GETTERS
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


    //SETTERS
    public void setAssetId(int assetId){
        this.assetId = assetId;
    }

    public void setModel(String model){
        this.model = model;
    }

    public void setAssigned(boolean assigned){
        this.assigned = assigned;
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


    //METHODS
    public double calculateCurrentValue(){
        double currentValue = (purchasePrice -  (purchasePrice *((double)10/100)*ageInYears));
        if (currentValue >= 0){
            return currentValue;
        } else {
            return 0;
        }
    }

    public double calculateTotalOwnershipCost(){
         return purchasePrice + totalRepairCost;
    }

    public double calculateRepairPercentage(){
        if (purchasePrice == 0){
            return 0.0;
        } else {
            return (totalRepairCost/purchasePrice)*100;
        }
    }

    public boolean needsReplacement(){
        if (ageInYears >= 5 | repairCount >= 3 | calculateRepairPercentage() >= 40){
            return true;
        } else {
            return false;
        }
    }

    public String getAssetCondition(String condition){
        if (needsReplacement()) {
            return "Replace";
        } else if (repairCount > 0) {
            return " Needs Monitoring";
        } else {
            return "Good";
        }
    }

    public void assignComputer(boolean assigned) {
        if (!assigned){
            this.assigned = false;
        } else {
            System.out.println("Already Assigned");
        }
    }

    public void releaseComputer(boolean assigned) {
        if (assigned) {
            this.assigned = true;
        } else {
            System.out.println("No assignment done yet");
        }
    }

    public void recordRepair(double cost){
        if (cost >= 0){
            repairCount += 1;
            totalRepairCost += cost;
        } else {
            System.out.println("Invalid Repair Cost");
        }
    }


}

