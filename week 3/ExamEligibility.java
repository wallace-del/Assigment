
import java.util.Scanner;

// Program to check exam eligibility with validation
public class ExamEligibility {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        double attendance;
        double marks;
        
        // Validating attendance percentage 
        do {
            System.out.print("Enter your attendance percentage (0-100): ");
            attendance = input.nextDouble();
            
            if (attendance < 0 || attendance > 100) {
                System.out.println("Invalid input! Enter a value between 0 and 100.");
            }
            
        } while (attendance < 0 || attendance > 100);
        
        // Validating average marks
        do {
            System.out.print("Enter your average marks (0-100): ");
            marks = input.nextDouble();
            
            if (marks < 0 || marks > 100) {
                System.out.println("Invalid input! Enter a value between 0 and 100.");
            }
            
        } while (marks < 0 || marks > 100);
        
        //Checking eligibility
        if (attendance >= 75 && marks >= 40) {
            System.out.println("Eligible for final exams.");
        } else {
            System.out.println("Not eligible.");
        }
        
        input.close();
    }
}