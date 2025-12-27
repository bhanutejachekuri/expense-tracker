package tracknsave_copy;

import java.util.Scanner;

public class CurrencyConverter {
    private static final double USD_TO_INR = 82.0;
    private static final double EUR_TO_INR = 90.0;
    private static final double GBP_TO_INR = 103.0;

    private double exchangeRate;

    public CurrencyConverter(double rate) {
        this.exchangeRate = rate;
    }

    public double convertToCurrency(double amount) {
        return amount * exchangeRate;
    }
    
    public static double getExchangeRateFromUser() {
        System.out.println("Select currency conversion option:");
        System.out.println("1. USD to INR (82.0)");
        System.out.println("2. EUR to INR (90.0)");
        System.out.println("3. GBP to INR (103.0)");
        System.out.print("Enter your choice (1-3): ");
        
        Scanner scanner = new Scanner(System.in);
        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                return USD_TO_INR;
            case 2:
                return EUR_TO_INR;
            case 3:
                return GBP_TO_INR;
            default:
                System.out.println("Invalid choice. Defaulting to USD to INR.");
                return USD_TO_INR;
        }
    }
}
