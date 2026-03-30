import java.util.Scanner;

public class ElectricBill {
    
    public static double calculateElectricBill(int units) {
        double bill = 0;

        if (units <= 100) {
            bill = units * 10;
        } else if (units <= 200) {
            bill = (100 * 10) + (units - 100) * 15;
        } else {
            bill = (100 * 10) + (100 * 15) + (units - 200) * 20;
        }

        return bill;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter units consumed: ");
        int units = input.nextInt();

        double totalBill = calculateElectricBill(units);

        System.out.println("Total Bill = KSh. " + totalBill);

        input.close();
    }
}