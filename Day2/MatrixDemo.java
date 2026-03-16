import java.util.Scanner;

/*
 Day 2 – Matrix Operations
 Topics:
 - 2D Arrays
 - Nested Loops
 - Matrix Addition
 - Matrix Multiplication
*/

public class MatrixDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int r = sc.nextInt();

        System.out.print("Enter number of columns: ");
        int c = sc.nextInt();

        int[][] A = new int[r][c];
        int[][] B = new int[r][c];
        int[][] sum = new int[r][c];

        System.out.println("Enter Matrix A:");

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                A[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter Matrix B:");

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                B[i][j] = sc.nextInt();
            }
        }

        // Matrix Addition
        System.out.println("Matrix Addition Result:");

        for (int i = 0; i < r; i++) {

            for (int j = 0; j < c; j++) {

                sum[i][j] = A[i][j] + B[i][j];
                System.out.print(sum[i][j] + " ");
            }

            System.out.println();
        }

        // Matrix Multiplication
        int[][] multiply = new int[r][c];

        System.out.println("Matrix Multiplication Result:");

        for (int i = 0; i < r; i++) {

            for (int j = 0; j < c; j++) {

                for (int k = 0; k < c; k++) {

                    multiply[i][j] += A[i][k] * B[k][j];
                }

                System.out.print(multiply[i][j] + " ");
            }

            System.out.println();
        }

        sc.close();
    }
}