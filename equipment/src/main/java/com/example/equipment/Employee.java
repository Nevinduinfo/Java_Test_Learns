package com.example.equipment;

public class Employee {
    private int employeeId;
    private String name;
    private double salary;
    private boolean active;

    public Employee(int employeeId, String name, double salary, boolean active){
        this.employeeId = employeeId;
        this.name = name;
        this.salary = salary;
        this.active = active;
    }

    public int getEmployeeId(){
        return employeeId;
    }
    public String getName(){
        return name;
    }
    public double getSalary(){
        return salary;
    }
    public boolean isActive(){
        return active;
    }

}
