package main;

public class HazardousCollector implements WasteCollector {
    private WasteCollector nextCollector;

    @Override
    public void setNextCollector(WasteCollector nextCollector) {
        this.nextCollector = nextCollector;
    }

    @Override
    public void collect(WasteContainer container) {
        if (container.getType().equalsIgnoreCase("Hazardous")) {
            System.out.println("Hazardous materials team processing container...");
            // Hazardous might need disposal even if not completely full due to safety
            if (container.getCapacity() >= 50) { 
                System.out.println("-> Disposing of Hazardous waste safely. Container emptied.");
            } else {
                System.out.println("-> Hazardous container level is safe. No collection needed.");
            }
        } else {
            // This is the end of the line! If it gets here, we don't know what it is.
            System.out.println("Error: Unidentified waste type (" + container.getType() + "). Cannot process.");
        }
    }
}