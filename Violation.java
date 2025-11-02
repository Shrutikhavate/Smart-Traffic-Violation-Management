package trafficSystem;

//Violation.java
import java.time.LocalDateTime;//LocalDateTime represents a date-time without a time-zone. 
import java.time.format.DateTimeFormatter;

public abstract class Violation 
{
	private
		String description;
		String timestamp;
	protected 
		final int BASE_FINE = 100; // Common base for fine calculation

	public Violation(String description) 
	{
		this.description = description;
		// Automatically set timestamp (Step 6)
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");
		LocalDateTime now = LocalDateTime.now();//This gets the current date and time from your computer (the exact moment when the object is created).
		this.timestamp = dtf.format(now);
		/*
 		This converts the date/time (now) into a formatted string (like "2025/11/02 14:30:55")
		and saves it inside the object’s variable timestamp.
		So now, every time a new violation is created,
		it will automatically store the current timestamp — like a digital record.
		 */
	}
 
	// Abstract method: must be implemented by all children (Polymorphism)
	public abstract double calculateFine();

	// Getters
	public String getDescription() 
	{
		return description;
	}
 
	public String getTimestamp() 
	{
		return timestamp;
	}

	public void displayViolationDetails() 
	{
     System.out.println("\n--- Violation Details ---");
     System.out.println("Type: " + description);
     System.out.println("Time: " + timestamp);
     System.out.println("Fine Amount: ₹" + calculateFine());

	}
}