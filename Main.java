public class Main{
    public static void main(String[] args){
        Products laptop = new Products(01L, "Laptop", 1999.99, true);
        Products camera = new Products(02L, "Camera", 800, false);

        System.out.println(laptop.name);
        laptop.displayDetails();
        System.out.println(laptop.isExpensive(799.99));
        System.out.println("$" + laptop.lateFee(10));
    }
}
