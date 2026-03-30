
import java.util.Scanner;

// Program to calculate volume and surface area of a cylinder
public class Cylinder {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        double radius, height;
        double volume, surfaceArea;
        
        // User to enter radius and height of the cylinder
        System.out.print("Enter the radius of the cylinder: ");
        radius = input.nextDouble();
        
        System.out.print("Enter the height of the cylinder: ");
        height = input.nextDouble();
        
        // Calculating volume and surface area
        volume = Math.PI * radius * radius * height;
        surfaceArea = 2 * Math.PI * radius * (radius + height);
        
        // Output the results
        System.out.println("Volume: " + volume);
        System.out.println("Surface Area: " + surfaceArea);
        
        input.close();
    }
}