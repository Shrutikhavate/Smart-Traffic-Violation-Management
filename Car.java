package trafficSystem;
//Car.java
public class Car extends Vehicle 
{
	private 
 		int seatingCapacity; 

 public Car(String registrationNumber, String ownerName, String vehicleColor, int seatingCapacity) {
     // Calls the Vehicle constructor
     super(registrationNumber, ownerName, vehicleColor, "Car"); 
     this.seatingCapacity = seatingCapacity;
 }

 @Override
 public void displayInfo() {
     super.displayInfo(); 
     System.out.println("Seating Capacity: " + seatingCapacity);
 }
}
