package com.example.Products_Base_for_SETTERS_UNDERSTAND;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
public class ProductController {
    private List<Product> listProcuts = new ArrayList<>();

    @PostMapping("/products")
    public Product addProduct(@RequestBody Product p){
        listProcuts.add(p);
        return p;
    }

    @GetMapping("/products")
    public List<Product> getProducts() {
        return listProcuts;
    }
}
