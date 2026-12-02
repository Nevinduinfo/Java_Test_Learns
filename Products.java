public class Products {
    private long id;
    private String name;
    private double price;
    private boolean availability;


    public Products(){}
    public Products(long id, String name, double price, boolean availability) {
        this.id= id;
        this.name = name;
        this.price = price;
        this.availability = availability;
    }
    //Getters
    public long getId(){
        return id;
    }
    public String getName() {
        return name;
    }
    public double getPrice(){
        return price;
    }
    public boolean getAvailability(){
        return availability;
    }

    //Setters
    public void setId(int id){
        this.id = id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setPrice(double price){
        if(price >= 0){
            this.price = price; //Validate entring value (Price cant be a negative value)
        } else {
            System.out.println("Invalid number");
        }
    }
    public void setAvailability(boolean availability){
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
