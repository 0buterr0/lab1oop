abstract class Aircraft {
    protected String model;
    protected int capacity;
    protected int loadCapacity;
    protected int range;
    protected double fuelBurn;

    public Aircraft(String model, int capacity, int loadCapacity, int range, double fuelBurn) {
        this.model = model;
        this.capacity = capacity;
        this.loadCapacity = loadCapacity;
        this.range = range;
        this.fuelBurn = fuelBurn;
    }

    public int getCapacity() { return capacity; }
    public int getLoadCapacity() { return loadCapacity; }
    public int getRange() { return range; }
    public double getFuelBurn() { return fuelBurn; }

    @Override
    public String toString() {
        return model + " | вместимость=" + capacity +
                ", груз=" + loadCapacity +
                ", дальность=" + range +
                ", расход=" + fuelBurn;
    }
}
