package main;

public class WasteContainer {
    private String type;
    private int capacity; // Let's say this represents how full it is in percentage (0-100)

    public WasteContainer(String type, int capacity) {
        this.type = type;
        this.capacity = capacity;
    }

    public String getType() {
        return this.type;
    }

    public int getCapacity() {
        return this.capacity;
    }
}