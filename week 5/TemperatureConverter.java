// Program to convert Fahrenheit to Celsius
public class TemperatureConverter {
    
    public static double convertToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }
    
    public static void main(String[] args) {
        double f = 98.6;
        System.out.println("Temperature in Celsius: " + convertToCelsius(f));
    }
}