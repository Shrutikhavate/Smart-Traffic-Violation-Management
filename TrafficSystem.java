package trafficSystem;

import java.util.Scanner;

public class TrafficSystem 
{
    private 
    	Vehicle[] vehicles = new Vehicle[10];
        Violation[][] violations = new Violation[10][10];
        int vehicleCount = 0;
        int[] violationCount = new int[10];
        Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) 
    {
        TrafficSystem system = new TrafficSystem();
        system.runSystem();
    }
    private void displayMenu() 
    {
        System.out.println("===============================");
        System.out.println("  TRAFFIC MANAGEMENT SYSTEM");
        System.out.println("===============================");
        System.out.println("1. Add Vehicle");
        System.out.println("2. Record Violation");
        System.out.println("3. Show Violations");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
    }
    public void runSystem() 
    {
        int choice = -1;
        while (choice != 4) 
        {
            displayMenu();
            try 
            {
                //choice = Integer.parseInt(scanner.nextLine());
            	choice = scanner.nextInt();
            	scanner.nextLine(); // to consume the leftover newline

                switch (choice) 
                {
                    case 1:
                        addVehicle();
                        break;
                    case 2:
                        addViolation();
                        break;
                    case 3:
                        showVehicleViolations();
                        break;
                    case 4:
                        System.out.println("🚦 Exiting System. Drive Safe!");
                        break;
                    default:
                        System.out.println("❌ Invalid choice.");
                }
            } catch (NumberFormatException e) 
            {
                System.out.println("❌ Enter a valid number.");
            }
        }
    }
    private void addVehicle() 
    {
        if (vehicleCount >= 10) 
        {
            System.out.println("❌ Vehicle limit reached (10).");
            return;
        }

        System.out.print("Enter Registration Number: ");
        String regNo = scanner.nextLine().toUpperCase();

        // Check duplicate
        for (int i = 0; i < vehicleCount; i++) 
        {
            if (vehicles[i].getRegistrationNumber().equals(regNo)) 
            {
                System.out.println("❌ Vehicle already exists.");
                return;
            }
        }

        System.out.print("Enter Owner Name: ");
        String owner = scanner.nextLine();
        System.out.print("Enter Color: ");
        String color = scanner.nextLine();
        System.out.print("Vehicle Type (1-Car / 2-Bike / 3-Truck): ");
        String type = scanner.nextLine();

        if (type.equals("1")) 
        {
            System.out.print("Enter Seating Capacity: ");
            int cap = Integer.parseInt(scanner.nextLine());
            vehicles[vehicleCount] = new Car(regNo, owner, color, cap);
        } 
        else if (type.equals("2")) 
        {
            System.out.print("Enter Engine Capacity (CC): ");
            int cc = Integer.parseInt(scanner.nextLine());
            vehicles[vehicleCount] = new Bike(regNo, owner, color, cc);
        } 
        else if (type.equals("3")) 
        {
            System.out.print("Enter Load Capacity (tons): ");
            double load = Double.parseDouble(scanner.nextLine());
            System.out.print("Enter Axle Count: ");
            int axles = Integer.parseInt(scanner.nextLine());
            vehicles[vehicleCount] = new Truck(regNo, owner, color, load, axles);
        } 
        else 
        {
            System.out.println("❌ Invalid type.");
            return;
        }

        System.out.println("✅ Vehicle added successfully!");
        vehicleCount++;
    }
    
    
    private int findVehicleIndex(String regNo) 
    {
        for (int i = 0; i < vehicleCount; i++) 
        {
            if (vehicles[i].getRegistrationNumber().equals(regNo)) 
            {
                return i;
            }
        }
        return -1;
    }
    
    
    private void addViolation() 
    {
        System.out.print("Enter Vehicle Registration Number: ");
        String regNo = scanner.nextLine().toUpperCase();

        int index = findVehicleIndex(regNo);
        if (index == -1) 
        {
            System.out.println("❌ Vehicle not found. Add it first.");
            return;
        }

        if (violationCount[index] >= 10) 
        {
            System.out.println("❌ Max violations reached for this vehicle.");
            return;
        }

        Vehicle vehicle = vehicles[index];
        System.out.println("\nSelect Violation Type for " + vehicle.getRegistrationNumber());
        System.out.println("1. Over Speeding");
        System.out.println("2. Red Light Jump");
        if (vehicle instanceof Bike) 
        {
            System.out.println("3. No Helmet");
        }

        System.out.print("Enter choice: ");
        String choice = scanner.nextLine();
        Violation newV = null;

        try 
        {
            if (choice.equals("1")) 
            {
                System.out.print("Enter Speed Limit (km/h): ");
                int limit = Integer.parseInt(scanner.nextLine());
                System.out.print("Enter Recorded Speed (km/h): ");
                int recorded = Integer.parseInt(scanner.nextLine());
                newV = new OverSpeed(limit, recorded);
            } 
            else if (choice.equals("2")) 
            {
                System.out.print("Enter Intersection Name: ");
                String location = scanner.nextLine();
                newV = new SignalJump(location);
            } 
            else if (choice.equals("3") && vehicle instanceof Bike) 
            {
                newV = new NoHelmet();
            } 
            else 
            {
                System.out.println("❌ Invalid choice or not applicable.");
                return;
            }
        } catch (NumberFormatException e) 
        {
            System.out.println("❌ Invalid input.");
            return;
        }

        violations[index][violationCount[index]] = newV;
        violationCount[index]++;
        System.out.println("✅ Violation recorded for " + regNo);
        newV.displayViolationDetails();
    }

    private void showVehicleViolations() 
    {
        System.out.print("Enter Registration Number: ");
        String regNo = scanner.nextLine().toUpperCase();

        int index = findVehicleIndex(regNo);
        if (index == -1) 
        {
            System.out.println("❌ Vehicle not found.");
            return;
        }

        vehicles[index].displayInfo();

        if (violationCount[index] == 0) 
        {
            System.out.println("🎉 No violations recorded.");
            return;
        }

        double totalFine = 0;
        System.out.println("\n--- Violation History ---");
        for (int i = 0; i < violationCount[index]; i++) 
        {
            violations[index][i].displayViolationDetails();
            totalFine += violations[index][i].calculateFine();
        }

        System.out.println("------------------------------");
        System.out.printf("Total Fine: ₹%.2f%n", totalFine);
    }

    
}

