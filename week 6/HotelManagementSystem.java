import java.util.Scanner;
import java.util.Random;

public class HotelManagementSystem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();

        // ===============================
        // 1D ARRAY – WEEKLY REVENUE
        // ===============================
        double[] revenue = new double[7];
        double total = 0;

        System.out.println("Enter revenue for 7 days:");

        for (int i = 0; i < 7; i++) {
            System.out.print("Day " + (i + 1) + ": ");
            revenue[i] = input.nextDouble();
            total += revenue[i];
        }

        double average = total / 7;

        System.out.println("\n--- Weekly Revenue Report ---");
        System.out.println("Total Revenue: " + total);
        System.out.println("Average Daily Revenue: " + average);

        // ===============================
        // 2D ARRAY – ROOM OCCUPANCY (ONE BRANCH)
        // ===============================
        int[][] occupancy = new int[5][10];

        // Assign random occupancy (0 or 1)
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 10; j++) {
                occupancy[i][j] = rand.nextInt(2); // 0 or 1
            }
        }

        System.out.println("\n--- Room Occupancy Per Floor ---");

        for (int i = 0; i < 5; i++) {
            int occupied = 0;
            int vacant = 0;

            for (int j = 0; j < 10; j++) {
                if (occupancy[i][j] == 1) {
                    occupied++;
                } else {
                    vacant++;
                }
            }

            System.out.println("Floor " + (i + 1) + 
                " -> Occupied: " + occupied + 
                ", Vacant: " + vacant);
        }

        // ===============================
        // 3D ARRAY – MULTIPLE BRANCHES
        // ===============================
        int[][][] chain = new int[3][5][10];
        int totalOccupied = 0;

        // Assign random occupancy
        for (int b = 0; b < 3; b++) {
            for (int f = 0; f < 5; f++) {
                for (int r = 0; r < 10; r++) {
                    chain[b][f][r] = rand.nextInt(2);

                    if (chain[b][f][r] == 1) {
                        totalOccupied++;
                    }
                }
            }
        }

        System.out.println("\n--- Hotel Chain Report ---");
        System.out.println("Total Occupied Rooms Across All Branches: " + totalOccupied);

        input.close();
    }
}