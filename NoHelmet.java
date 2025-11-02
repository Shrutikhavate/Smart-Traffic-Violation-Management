package trafficSystem;

//NoHelmet.java

public class NoHelmet extends Violation 
{
 // No specific attributes needed.

 public NoHelmet() 
 {
     super("Driving Without a Helmet");
 }

 // Polymorphism: Unique fine calculation logic
 @Override
 public double calculateFine() 
 {
     // No Helmet Fine (Example: Standard penalty)
     return 1000.00; // ₹1,000
 }
}