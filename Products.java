public class Products {
    long id;
    String name;
    double price;
    boolean availability;

    public Products(long id, String name, double price, boolean availability) {
        this.id= id;
        this.name = name;
        this.price = price;
        this.availability = availability;
    }

    public void displayDetails(){
        System.out.println(id + " - " + name + " $ " + price);
    }
    public double lateFee(int lateDays){
        return lateDays * 2.50;
    }
    public boolean isExpensive(double budget){
        return price > budget;
    }
}
