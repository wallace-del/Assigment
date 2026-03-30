// Program to calculate fare
public class FareCalculator {
    
    public static double calculateFare(double distance) {
        return distance * 50;
    }
    
    public static void main(String[] args) {
        double distance = 10;
        System.out.println("Total fare: KSh " + calculateFare(distance));
    }
}