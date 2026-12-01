package com.example.equipment;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EquipmentController {

    @GetMapping("/equipment")
    public EquipmentItem getEquipment(){
        EquipmentItem laptop = new EquipmentItem(10l, "Laptop",999.09, true);
        return laptop;
    }
}
