import java.util.Scanner;

/*
 Day 2 – Control Statements and Arrays
 Topics Covered:
 - If Else
 - Switch Case
 - Loops
 - 1D Arrays
 - Pattern Printing
*/

public class ControlStatementsDemo {

    // Check positive or negative
    public static void checkNumber(int n) {

        if (n > 0) {
            System.out.println("Number is Positive");
        } else if (n < 0) {
            System.out.println("Number is Negative");
        } else {
            System.out.println("Number is Zero");
        }
    }

    // Switch example
    public static void showDay(int d) {

        switch (d) {

            case 1:
                System.out.println("Monday");
                break;

            case 2:
                System.out.println("Tuesday");
                break;

            case 3:
                System.out.println("Wednesday");
                break;

            case 4:
                System.out.println("Thursday");
                break;

            case 5:
                System.out.println("Friday");
                break;

            case 6:
            case 7:
                System.out.println("Weekend");
                break;

            default:
                System.out.println("Invalid Day");
        }
    }

    // Star Pattern
    public static void printStars(int rows) {

        for (int i = 1; i <= rows; i++) {

            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // If-Else Example
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        checkNumber(num);

        // Switch Example
        System.out.print("Enter day number (1-7): ");
        int day = sc.nextInt();
        showDay(day);

        // 1D Array Example
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        int total = 0;

        System.out.println("Enter array values:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            total += arr[i];
        }

        System.out.println("Sum of elements = " + total);

        // Pattern Printing
        System.out.print("Enter rows for star pattern: ");
        int rows = sc.nextInt();

        printStars(rows);

        sc.close();
    }
}