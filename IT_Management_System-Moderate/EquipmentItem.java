public class EquipmentItem {
    //Task 2.1 Create the class and constructor
    long id;
    String name;
    double replacementCost;
    boolean available;

    public EquipmentItem(long id, String name, double replacementCost, boolean available){
        this.id = id;
        this.name = name;
        this.replacementCost = replacementCost;
        this.available = available;
    }

    //Task 2.2 Implement Methods
    public void displayDetails(){
        System.out.println(id + " - " + name + " - " + replacementCost  + " - " + available);
    }

    public double calculateLateFee(int daysLate){
        return daysLate * 250;
    }

    public boolean isExpensive(double threshold){
        return replacementCost > threshold;
    }

    public void borrowItem(){
        available = false;
    }
    public void returnItem(){
        available = true;
    }
}