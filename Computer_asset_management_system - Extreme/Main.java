public class Main {
    public static void main(String[] args){
        //Task 3.6 — Object identity and references
        ComputerAsset pc1 = new ComputerAsset(501,"HP Probook", 200000, 3, false, 0);
        ComputerAsset pc2 = pc1;
        ComputerAsset pc3 = pc1;

        pc3.assignComputer();

        pc1.recordRepair();
        pc3.recordRepair();
        pc3.recordRepair();

        System.out.println(pc1.assigned);
        System.out.println(pc2.assigned);
        System.out.println(pc3.assigned);

        System.out.println(pc1.repairCount);
        System.out.println(pc2.repairCount);
        System.out.println(pc3.repairCount);

        System.out.println(pc1 == pc2);
        System.out.println(pc1 == pc3);

        System.out.println(pc1.needsReplacement());
        System.out.println(pc2.needsReplacement());
    }
}