package trafficSystem;

//SignalJump.java

public class SignalJump extends Violation 
{
 private 
 	String intersection;

 public SignalJump(String intersection) 
 {
     super("Red Light Violation at " + intersection);//constructor chaining
     this.intersection = intersection;
 }

 // Polymorphism: Unique fine calculation logic
 @Override
 public double calculateFine() 
 {
     // Red Light Fine (Example: Fixed high penalty)
     return 5000.00; // ₹5,000
 }
}
