public class Main{
    public static void main(String[] args){
        Products laptop = new Products(01L, "Laptop", 1999.99, true);
        Products camera = new Products(02L, "Camera", 800, false);

        System.out.println(laptop.getAvailability());

        System.out.println(laptop.getPrice());
        laptop.setPrice(2500);
        System.out.println(laptop.getPrice());
    }
}
