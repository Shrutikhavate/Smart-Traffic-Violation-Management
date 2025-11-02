package trafficSystem;

//OverSpeed.java

public class OverSpeed extends Violation 
{
 private 
 	int speedLimit;
    int recordedSpeed;

 public OverSpeed(int speedLimit, int recordedSpeed) 
 {
     // Updated description to reflect the context
     super("Over Speeding (Limit: " + speedLimit + " km/h)"); 
     this.speedLimit = speedLimit;
     this.recordedSpeed = recordedSpeed;
 }

 // Polymorphism: Unique fine calculation logic
 @Override 
 public double calculateFine() 
 {
     int overBy = recordedSpeed - speedLimit;
     
     // Tiered Fine Structure in Rupees (Example penalties)
     if (overBy <= 10) 
     {
         return 1000.00; // ₹1,000 for slightly over
     } 
     else if (overBy <= 30) 
     {
         return 2000.00; // ₹2,000 for moderately over
     } 
     else 
     {
         return 4000.00; // ₹4,000 for severely over
     }
 }
}