public class Main {
    public static void main(String[] args){
        //Task 2.3 Create Objects
        EquipmentItem laptop = new EquipmentItem(101L, "Laptop", 185000, true);
        EquipmentItem printer = new EquipmentItem(102L, "Printer", 45000, true);
        EquipmentItem monitor = new EquipmentItem(103L, "Monitor", 65000, false);

        laptop.displayDetails();
        printer.displayDetails();
        monitor.displayDetails();

        System.out.println(laptop.calculateLateFee(5));

        System.out.println(printer.isExpensive(50000));

        laptop.borrowItem();

        monitor.returnItem();

        System.out.println(laptop.available);
        System.out.println(monitor.available);
    }
}