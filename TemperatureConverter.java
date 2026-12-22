import java.util.Scanner;

public class TemperatureConverter {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Temperature Converter ===");
        System.out.println("1. Celsius to Fahrenheit");
        System.out.println("2. Fahrenheit to Celsius");
        System.out.println("3. Celsius to Kelvin");
        System.out.println("4. Kelvin to Celsius");
        System.out.print("Choose an option (1-4): ");
        int choice = scanner.nextInt();

        if (choice < 1 || choice > 4) {
            System.out.println("Invalid option.");
            scanner.close();
            return;
        }

        System.out.print("Enter the temperature: ");
        double value = scanner.nextDouble();
        double result;

        switch (choice) {
            case 1:
                result = value * 9 / 5 + 32;
                System.out.printf("%.2f °C = %.2f °F%n", value, result);
                break;
            case 2:
                result = (value - 32) * 5 / 9;
                System.out.printf("%.2f °F = %.2f °C%n", value, result);
                break;
            case 3:
                result = value + 273.15;
                System.out.printf("%.2f °C = %.2f K%n", value, result);
                break;
            case 4:
                result = value - 273.15;
                System.out.printf("%.2f K = %.2f °C%n", value, result);
                break;
        }

        scanner.close();
    }
}