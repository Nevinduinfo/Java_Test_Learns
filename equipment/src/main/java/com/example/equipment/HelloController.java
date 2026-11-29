package com.example.equipment;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello(){
        return "Hello from SpringBoot";
    }

    @GetMapping("/name")
    public String getName(){
        return "Kamal";
    }

    @GetMapping("/price")
    public double getPrice(){
        return 75000;
    }

    @GetMapping("/availability")
    public boolean availability(){
        return true;
    }
}
