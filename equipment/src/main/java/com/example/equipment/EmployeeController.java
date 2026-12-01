package com.example.equipment;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {

    @GetMapping("/employee")
    public Employee getEmployee(){
        Employee em1 = new Employee(101,"Kamal",75000, true);
        return em1;
    }

    @GetMapping("/employe/salary")
    public double getEmployeeSalary(){
        Employee em1 = getEmployee();
        return em1.getSalary();
    }

    @GetMapping("/employee/active")
    public boolean isEmployeeActive(){
        Employee em1 = getEmployee();
        return em1.isActive();
    }
}
