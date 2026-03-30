package week7;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class SalesTotal {
    public static void main(String[] args) {
        
        double total = 0;

        try {
            // Open the file for reading
            BufferedReader reader = new BufferedReader(new FileReader("sales.txt"));
            
            String line;

            // Read each line (transaction)
            while ((line = reader.readLine()) != null) {
                double amount = Double.parseDouble(line); // convert text to number
                total += amount;
            }

            // Close the file
            reader.close();

            // Display total sales
            System.out.println("Total Sales for the Day: " + total);

        } catch (IOException e) {
            System.out.println("Error reading the file.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format in file.");
        }
    }
}