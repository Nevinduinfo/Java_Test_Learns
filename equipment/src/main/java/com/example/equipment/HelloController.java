package com.example.equipment;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/hello")
    public String hello(){
        return "Hello Spring Boot";
    }

    @GetMapping("/name")
    public String name(){
        return "My name is Nevindu";
    }

    @GetMapping("/salary")
    public double salary(){
        return 95000;
    }

    @GetMapping("/available")
    public boolean available(){
        return true;
    }
}