package main;

public class OrganicCollector implements WasteCollector {
    private WasteCollector nextCollector;

    @Override
    public void setNextCollector(WasteCollector nextCollector) {
        this.nextCollector = nextCollector;
    }

    @Override
    public void collect(WasteContainer container) {
        if (container.getType().equalsIgnoreCase("Organic")) {
            System.out.println("Organic truck processing container...");
            if (container.getCapacity() >= 80) { // Collects if 80% or more full
                System.out.println("-> Disposing of Organic waste. Container emptied.");
            } else {
                System.out.println("-> Organic container is not full enough to collect yet.");
            }
        } else if (this.nextCollector != null) {
            this.nextCollector.collect(container); // Pass it down the chain
        }
    }
}