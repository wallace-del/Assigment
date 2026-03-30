package week7;

import java.io.*;
import java.util.Scanner;

// Program to write student records to a binary file
public class WriteResults {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        try {
            DataOutputStream dos = new DataOutputStream(
                new FileOutputStream("results.dat"));
            
            System.out.print("Enter number of students: ");
            int n = input.nextInt();
            
            input.nextLine(); // clear buffer
            
            for (int i = 0; i < n; i++) {
                System.out.println("\nEnter details for student " + (i + 1));
                
                System.out.print("Name: ");
                String name = input.nextLine();
                
                System.out.print("Registration Number: ");
                String regNo = input.nextLine();
                
                System.out.print("Total Marks: ");
                double marks = input.nextDouble();
                input.nextLine(); // clear buffer
                
                // Write data to file
                dos.writeUTF(name);
                dos.writeUTF(regNo);
                dos.writeDouble(marks);
            }
            
            dos.close();
            System.out.println("\nStudent records saved successfully!");
            
        } catch (IOException e) {
            System.out.println("Error writing to file.");
        }
        
        input.close();
    }
}