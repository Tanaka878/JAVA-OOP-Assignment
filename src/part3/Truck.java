package part3;

/**
 * Truck subclass - represents heavy-duty vehicles
 */
class Truck extends Vehicle {
    
    public Truck(String make, String model, int year) {
        super(make, model, year);
    }
    
    @Override
    public void startEngine() {
        if (engineRunning) {
            System.out.println("Truck engine is already running");
            return;
        }
        
        System.out.println("Truck engine starting... *RUMBLE RUMBLE* - Powerful diesel roar!");
        engineRunning = true;
    }
    
    @Override
    public double fuelEfficiency() {
        // Trucks have lower fuel efficiency due to size and weight
        return 8.0; // 8 MPG for trucks
    }
}