package part3;

/**
 * Car subclass - represents passenger vehicles
 */
class Car extends Vehicle {
    
    public Car(String make, String model, int year) {
        super(make, model, year);
    }
    
    @Override
    public void startEngine() {
        if (engineRunning) {
            System.out.println("Car engine is already running");
            return;
        }
        
        System.out.println("Car engine started smoothly... *vroooom*");
        engineRunning = true;
    }
    
    @Override
    public double fuelEfficiency() {
        // Cars typically have good fuel efficiency
        return 25.0; // 25 MPG for cars
    }
}