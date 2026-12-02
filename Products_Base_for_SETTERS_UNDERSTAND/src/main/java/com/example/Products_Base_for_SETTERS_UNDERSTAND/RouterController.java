package com.example.Products_Base_for_SETTERS_UNDERSTAND;

import org.springframework.web.bind.annotation.*;

@RestController()
public class RouterController {
    @GetMapping("/router")
    public Router getRouter(){
        Router r1 = new Router(501, "Cisco ISR 4331", "192.168.1.1", 150000, true );
        return r1;
    }
    @PostMapping("/router")
    public Router addRouter(@RequestBody Router r){
        return r;
    }
}
