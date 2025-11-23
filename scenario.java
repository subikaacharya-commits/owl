import java.util.Scanner;

/**
 * Write a description of class scenario here.
 *
 * @author (Subika)
 * @version (v1.0)
 */
public class scenario
{
    public static void main(String[] args) {
        
        // Declaring variables for the charges and conditions
        double baseFare = 30.0;   
        double perKmCharge = 10.0;
        double perMinuteCharge = 2.0; 
        double nightTimeSurcharge = 5.0; 
        double discountAmount = 5.0;
        double longDistanceDiscount = 0.9; 
        
        // Creating a scanner for input
        Scanner scanner = new Scanner(System.in);
        
        // Inputs from the user
        System.out.print("Enter distance in kilometers: ");
        double distance = scanner.nextDouble();
        
        System.out.print("Enter time in minutes: ");
        double time = scanner.nextDouble();
        
        System.out.print("Is the person local (true/false): ");
        boolean isLocal = scanner.nextBoolean();
        
        System.out.print("Is it night time (true/false): ");
        boolean isNightTime = scanner.nextBoolean();
        
        // Initialize the total fare
        double totalFare = baseFare;
        
        // Calculating fare based on distance and time
        totalFare += distance * perKmCharge;
        totalFare += time * perMinuteCharge;
        
        
        if (isLocal) {
            totalFare -= discountAmount;
        }
        
        if (distance >= 2) {
            totalFare *= longDistanceDiscount; 
        }
        
        if (isNightTime) {
            totalFare += nightTimeSurcharge; 
        }
        
        // Output the final fare
        System.out.println("The total fare is: " + totalFare);
        
        // Closing the scanner
        scanner.close();
    }
}

