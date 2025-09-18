package part3;

/**
 * Abstract Vehicle superclass - defines common structure and behavior
 */
public abstract class Vehicle {
    // Common attributes
    protected String make;
    protected String model;
    protected int year;
    protected boolean engineRunning;
    
    // Constructor
    public Vehicle(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.engineRunning = false;
    }
    
    // Abstract methods that must be implemented by subclasses
    public abstract void startEngine();
    public abstract double fuelEfficiency(); // Miles per gallon
    
    // Common method available to all vehicles
    public void displayInfo() {
        System.out.printf("Vehicle: %s %s (%d)%n", make, model, year);
        System.out.printf("Engine: %s%n", engineRunning ? "Running" : "Off");
        System.out.printf("Fuel Efficiency: %.1f MPG%n", fuelEfficiency());
        System.out.println();
    }
    
    // Getters
    public boolean isEngineRunning() { return engineRunning; }
    public String getMake() { return make; }
    public String getModel() { return model; }
    public int getYear() { return year; }
}