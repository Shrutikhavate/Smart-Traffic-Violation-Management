package trafficSystem;

public class Vehicle 
{
    // Encapsulated attributes (private)
    private 
    	String registrationNumber;
    	String ownerName;
    	String vehicleColor;
    
    // Protected attribute accessible to child classes (Car, Truck, etc.)
    protected 
    	String vehicleType; 

    // Constructor using 'this'
    public Vehicle(String registrationNumber, String ownerName, String vehicleColor, String vehicleType) {
        this.registrationNumber = registrationNumber;
        this.ownerName = ownerName;
        this.vehicleColor = vehicleColor;
        this.vehicleType = vehicleType;
    }

    // Getter for reading private data (Encapsulation)
    public String getRegistrationNumber() {
        return registrationNumber;
    }

    // Method to display base info
    public void displayInfo() {
        System.out.println("--- Vehicle Info ---");
        System.out.println("Type: " + vehicleType);
        System.out.println("Reg. No.: " + registrationNumber);
        System.out.println("Owner: " + ownerName);
        System.out.println("Color: " + vehicleColor);
    }
}