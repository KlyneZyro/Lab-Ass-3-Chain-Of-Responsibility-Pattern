package main;

public class RecyclableCollector implements WasteCollector {
    private WasteCollector nextCollector;

    @Override
    public void setNextCollector(WasteCollector nextCollector) {
        this.nextCollector = nextCollector;
    }

    @Override
    public void collect(WasteContainer container) {
        if (container.getType().equalsIgnoreCase("Recyclable")) {
            System.out.println("Recyclable truck processing container...");
            if (container.getCapacity() >= 80) {
                System.out.println("-> Disposing of Recyclable waste. Container emptied.");
            } else {
                System.out.println("-> Recyclable container is not full enough to collect yet.");
            }
        } else if (this.nextCollector != null) {
            this.nextCollector.collect(container);
        }
    }
}