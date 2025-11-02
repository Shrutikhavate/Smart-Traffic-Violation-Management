package trafficSystem;

public class Truck extends Vehicle 
{
    // Specific attributes for Truck
    private 
    	double loadCapacityTons; // The maximum allowed weight
    	int axleCount;           // Number of axles for compliance checks

    
    public Truck(String registrationNumber, String ownerName, String vehicleColor, double loadCapacityTons, int axleCount) 
    {
        // Calls the Vehicle constructor, sets vehicleType as "Truck"
        super(registrationNumber, ownerName, vehicleColor, "Truck"); 
        this.loadCapacityTons = loadCapacityTons;
        this.axleCount = axleCount;
    }

    // Override displayInfo to show Truck-specific details
    public void displayInfo() 
    {
        super.displayInfo(); // Calls the parent's displayInfo
        System.out.println("Load Capacity: " + loadCapacityTons + " tons");
        System.out.println("Axle Count: " + axleCount);
    }
    
    // Getter for specific attribute
    public double getLoadCapacityTons() 
    {
        return loadCapacityTons;
    }
}