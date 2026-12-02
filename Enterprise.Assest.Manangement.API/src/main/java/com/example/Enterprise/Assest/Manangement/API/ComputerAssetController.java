package com.example.Enterprise.Assest.Manangement.API;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ComputerAssetController {
    @GetMapping("/ComputerAsset")
    public ComputerAsset getComputerAsset(){

        ComputerAsset laptop = new ComputerAsset(501, "HP Probook 440 G7", 200000, 3,2,30000, false);
        return laptop;
    }

    @GetMapping("/asset/value")
    public double getCurrentValue(){
        ComputerAsset laptop = getComputerAsset();
        return laptop.calculateCurrentValue();
    }

    @GetMapping("/asset/totalcost")
    public double getTotalCost(){
        ComputerAsset laptop = getComputerAsset();
        return laptop.getTotalRepairCost();
    }

    @GetMapping("/asset/repairpercentage")
    public double getRepairPercentage(){
        ComputerAsset laptop = getComputerAsset();
        return laptop.calculateRepairPercentage();
    }

    @GetMapping("/asset/replacement")
    public boolean isComputerReplacement(){
        ComputerAsset laptop = getComputerAsset();
        return laptop.needsReplacement();
    }

    @GetMapping("/asset/condition")
    public String getComputerCondition(){
        ComputerAsset laptop = getComputerAsset();
        return getComputerCondition();
    }



}
