package PracticeSessions.DSA;
import java.util.Scanner;

public class KrishnamurthyNumber {

    // Method to calculate factorial of a digit
    private static int factorial(int n) {
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    // Method to check if a number is Krishnamurthy
    private static boolean isKrishnamurthy(int num) {
        if (num < 0) return false; // Negative numbers are not considered

        int sum = 0;
        int temp = num;

        while (temp > 0) {
            int digit = temp % 10;
            sum += factorial(digit);
            temp /= 10;
        }

        return sum == num;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");

        // Input validation
        if (!sc.hasNextInt()) {
            System.out.println("Invalid input. Please enter an integer.");
            sc.close();
            return;
        }

        int number = sc.nextInt();
        sc.close();

        if (isKrishnamurthy(number)) {
            System.out.println(number + " is a Krishnamurthy number.");
        } else {
            System.out.println(number + " is NOT a Krishnamurthy number.");
        }
    }
}

