package com.example.Products_Base_for_SETTERS_UNDERSTAND;

import org.springframework.web.bind.annotation.*;

@RestController
public class ProductController {
    @GetMapping("/product")
    public Product getProduct(){
        Product p1 = new Product(101L,"Laptop", 185000);
        return p1;
    }

    @PostMapping("/product")
    public Product addProduct(@RequestBody Product p){
        return p;
    }
}
