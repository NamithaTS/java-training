import java.util.Scanner;

/*
 Day 1 – Java Basics Practice
 Topics:
 - Java syntax
 - Variables & Data types
 - Operators
 - Methods
 - User Input
*/

public class BasicCalculator {

    // Addition method
    static double addition(double x, double y) {
        return x + y;
    }

    // Subtraction method
    static double subtraction(double x, double y) {
        return x - y;
    }

    // Multiplication method
    static double multiplication(double x, double y) {
        return x * y;
    }

    // Division method
    static double division(double x, double y) {
        if (y == 0) {
            System.out.println("Error: Division by zero is not allowed.");
            return 0;
        }
        return x / y;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("------ Java Calculator ------");

        System.out.print("Enter first value: ");
        double a = sc.nextDouble();

        System.out.print("Enter second value: ");
        double b = sc.nextDouble();

        System.out.println("Select operation");
        System.out.println("1. Addition (+)");
        System.out.println("2. Subtraction (-)");
        System.out.println("3. Multiplication (*)");
        System.out.println("4. Division (/)");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        double answer = 0;

        switch (choice) {
            case 1:
                answer = addition(a, b);
                break;

            case 2:
                answer = subtraction(a, b);
                break;

            case 3:
                answer = multiplication(a, b);
                break;

            case 4:
                answer = division(a, b);
                break;

            default:
                System.out.println("Invalid choice");
                sc.close();
                return;
        }

        System.out.println("Result = " + answer);

        sc.close();
    }
}