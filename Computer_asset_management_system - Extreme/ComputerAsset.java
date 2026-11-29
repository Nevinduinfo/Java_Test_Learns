public class ComputerAsset {
    //Task 3.1 - Design the class, instance variable and constructors
    int assetId;
    String model;
    double purchasePrice;
    int ageInYears;
    boolean assigned;
    int repairCount;

    public ComputerAsset(int assetId, String model, double purchasePrice, int ageInYears, boolean assigned, int repairCount) {
        this.assetId = assetId;
        this.model = model;
        this.purchasePrice = purchasePrice;
        this.ageInYears = ageInYears;
        this.assigned = assigned;
        this.repairCount = repairCount;
    }

    //Task 3.2 Calculate current value
    public double calculateCurrentValue(int ageInYears) {
        double newPrice = purchasePrice - ((ageInYears * 10 / 100) * purchasePrice);
        if (newPrice < 0) {
            return 0;
        } else {
            return newPrice;
        }
    }

    //Task 3.3 — Implement assignment behaviour
    public void assignComputer() {
        if (!assigned) {
            assigned = true;
            System.out.println("Computer assigned successfully");
        } else {
            System.out.println("Computer is already assigned");
        }
    }

    public void releaseComputer() {
        assigned = false;
    }

    public void recordRepair() {
        repairCount += 1;
    }

    //Task 3.5 - Make decisions
    public boolean needsReplacement() {
        if (ageInYears >= 5 | repairCount >= 3) {
            return true;
        }else {
            return false;
        }
    }
}