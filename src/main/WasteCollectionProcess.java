package main;

public class WasteCollectionProcess {
    public static void main(String[] args) {
        // 1. Create the context/chain
        WasteCollectionChain dispatcher = new WasteCollectionChain();

        // 2. Create some sample containers
        WasteContainer bin1 = new WasteContainer("Organic", 95);
        WasteContainer bin2 = new WasteContainer("Recyclable", 40); // Not full enough
        WasteContainer bin3 = new WasteContainer("Hazardous", 60);
        WasteContainer bin4 = new WasteContainer("Electronic", 100); // Unknown type

        // 3. Trigger the process for each
        System.out.println("--- Processing Bin 1 ---");
        dispatcher.processWaste(bin1);

        System.out.println("\n--- Processing Bin 2 ---");
        dispatcher.processWaste(bin2);

        System.out.println("\n--- Processing Bin 3 ---");
        dispatcher.processWaste(bin3);

        System.out.println("\n--- Processing Bin 4 ---");
        dispatcher.processWaste(bin4);
    }
}