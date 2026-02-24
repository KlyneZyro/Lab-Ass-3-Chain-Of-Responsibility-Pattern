package main;

public class WasteCollectionChain {
    private WasteCollector firstCollector;

    public WasteCollectionChain() {
        // Initialize the chain
        this.firstCollector = new OrganicCollector();
        WasteCollector c2 = new RecyclableCollector();
        WasteCollector c3 = new HazardousCollector();

        // Link them together
        firstCollector.setNextCollector(c2);
        c2.setNextCollector(c3);
    }

    public void processWaste(WasteContainer container) {
        firstCollector.collect(container);
    }
}