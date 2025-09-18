package part3;

/**
 * Main demonstration class
 */
public class TransportationSystemDemo {
    public static void main(String[] args) {
        System.out.println("=== SIMPLE TRANSPORTATION SYSTEM ===\n");
        
        // Create vehicles using polymorphism
        Vehicle car1 = new Car("Toyota", "Camry", 2022);
        Vehicle car2 = new Car("Honda", "Civic", 2021);
        Vehicle truck1 = new Truck("Ford", "F-150", 2020);
        Vehicle truck2 = new Truck("Chevrolet", "Silverado", 2019);
        
        // Store in array to demonstrate polymorphism
        Vehicle[] fleet = {car1, car2, truck1, truck2};
        
        System.out.println("1. INITIAL VEHICLE STATUS:");
        for (Vehicle vehicle : fleet) {
            vehicle.displayInfo();
        }
        
        System.out.println("2. STARTING ALL ENGINES (Polymorphism Demo):");
        for (Vehicle vehicle : fleet) {
            vehicle.startEngine(); // Same method call, different behavior
        }
        System.out.println();
        
        System.out.println("3. UPDATED VEHICLE STATUS:");
        for (Vehicle vehicle : fleet) {
            vehicle.displayInfo();
        }
        
        System.out.println("4. FUEL EFFICIENCY COMPARISON:");
        for (Vehicle vehicle : fleet) {
            System.out.printf("%s %s: %.1f MPG%n", 
                             vehicle.getMake(), vehicle.getModel(), vehicle.fuelEfficiency());
        }
        System.out.println();
        
        System.out.println("5. ATTEMPTING TO START ALREADY RUNNING ENGINES:");
        for (Vehicle vehicle : fleet) {
            vehicle.startEngine(); // Will show "already running" messages
        }
        
        System.out.println("\n=== OOP PRINCIPLES DEMONSTRATED ===");
        System.out.println("✓ INHERITANCE: Car and Truck inherit from Vehicle");
        System.out.println("✓ POLYMORPHISM: Same method calls produce different behaviors");
        System.out.println("✓ METHOD OVERRIDING: startEngine() and fuelEfficiency() customized per subclass");
        System.out.println("✓ ABSTRACTION: Vehicle defines contract, subclasses implement specifics");
    }
}