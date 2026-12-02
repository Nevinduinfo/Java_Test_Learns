package com.example.Products_Base_for_SETTERS_UNDERSTAND;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController()
public class NetworkDeviceController {
    List<NetworkDevice> listDevice = new ArrayList<>();

    @PostMapping("/devices")
    public NetworkDevice addDevice(@RequestBody NetworkDevice n){
        listDevice.add(n);
        return n;
    }

    @GetMapping("/devices")
    public List<NetworkDevice> getDevices(){
        return listDevice;
    }

    @GetMapping("/devices/count")
    public int getCountDevice(){
        return listDevice.size();
    }
}
