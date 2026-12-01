package com.example.IT_MANAGEMENT_SYSTEM_SPRINGBOOT;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class NetwordSwitchController {
    @GetMapping("/switch")
    public NetworkSwitch getNetworkSwitch(){
        NetworkSwitch device1 = new NetworkSwitch(1001,"CISCO Catalyst", 24, 18, 125000, true);
        return device1;
    }

    @GetMapping("/switch/model")
    public String getNetworkSwitchModel(){
        NetworkSwitch device1 = getNetworkSwitch();
        return device1.getModel();
    }

    @GetMapping("/switch/price")
    public double getNetworkSwitchPrice(){
        NetworkSwitch device1 = getNetworkSwitch();
        return device1.getPrice();
    }

    @GetMapping("/switch/freeports")
    public int getNetworkSwitchFreePorts(){
        NetworkSwitch device1 = getNetworkSwitch();
        return device1.calculateFreePorts();
    }

    @GetMapping("/switch/utilization")
    public double getNetworkSwitchUtilization(){
        NetworkSwitch device1 = getNetworkSwitch();
        return device1.calculateUtilization();
    }

    @GetMapping("/switch/full")
    public boolean isNetworkSwitchFull(){
        NetworkSwitch device1 = getNetworkSwitch();
        return device1.isFullyOccupied();
    }


}
