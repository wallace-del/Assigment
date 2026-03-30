package week7;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

// Program to store borrowed book titles in a text file
public class BorrowedBooks {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        try {
            // Open file in append mode
            FileWriter writer = new FileWriter("borrowed_books.txt", true);
            
            // Prompt user
            System.out.print("Enter book title: ");
            String title = input.nextLine();
            
            // Write title to file
            writer.write(title + "\n");
            
            // Close writer
            writer.close();
            
            // Confirmation message
            System.out.println("Book title stored successfully!");
            
        } catch (IOException e) {
            System.out.println("Error writing to file.");
        }
        
        input.close();
    }
}