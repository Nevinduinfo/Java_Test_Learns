public class Employee{
    int employeeId;
    String name;
    double salary;
    boolean active; //Task 1.1- Completed.

    public Employee(int employeeId, String name, double price, boolean active){
        this.employeeId = employeeId;
        this.name = name;
        this.salary = salary;
        this.active = active; //Task 1.2 - Create parameterized constructor
    }

    //Task 1.4 - Creating a method
    public void displayDetails() {
        System.out.println(employeeId + " - " + name + " - " + salary + " - " + active );
    }
}

//Which part of your class represents state? - Task 1.1 where we created our instance variables
//Which part represents behaviour? - Task 1.4 where we create methods
//How many Employee objects have you created? 2