public class Main{
    public static void main(String[] args){
        //Task 1.3 - Create Objects
        Employee employee1 = new Employee(101,"Kamal",75000,true);
        Employee employee2 = new Employee(102,"Nimal",85000,false);

        employee1.displayDetails();
        employee2.displayDetails();
    }
}