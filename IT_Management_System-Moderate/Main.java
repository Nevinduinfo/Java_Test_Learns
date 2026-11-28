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

        //Task 2.4 — Reference variables
        EquipmentItem backupItem = laptop;
        backupItem.name = "HP Probook";

        System.out.println(laptop.name);

//      What is the printed name? HP Probook
//      Did you create a fourth object? no its a reference of laptop object
//      Why did the original laptop's name change? because its shared same identity of laptop object

    }
}