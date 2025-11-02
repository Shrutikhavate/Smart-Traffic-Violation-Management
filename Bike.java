package trafficSystem;

//Bike.java
public class Bike extends Vehicle 
{
	private 
 		int engineCapacityCC; 

	public Bike(String registrationNumber, String ownerName, String vehicleColor, int engineCapacityCC) 
	{
		super(registrationNumber, ownerName, vehicleColor, "Bike"); 
		this.engineCapacityCC = engineCapacityCC;
	}

	public void displayInfo() 
	{
		super.displayInfo(); 
		System.out.println("Engine Capacity: " + engineCapacityCC + "cc");
	}
}