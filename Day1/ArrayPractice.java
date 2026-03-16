import java.util.Scanner;
import java.util.Arrays;

/*
 Day 1 – Array Practice
 Topics Covered:
 - Arrays
 - Loops
 - Searching
 - Sorting
 - Reversing
*/

public class ArrayPractice {

    // Method to search element
    public static int linearSearch(int arr[], int value) {

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == value) {
                return i;
            }
        }
        return -1;
    }

    // Method to reverse array
    public static void reverseArray(int arr[]) {

        int left = 0;
        int right = arr.length - 1;

        while (left < right) {

            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Sorting array
        Arrays.sort(arr);
        System.out.println("Sorted Array: " + Arrays.toString(arr));

        // Searching element
        System.out.print("Enter element to search: ");
        int target = sc.nextInt();

        int position = linearSearch(arr, target);

        if (position != -1) {
            System.out.println("Element found at index: " + position);
        } else {
            System.out.println("Element not present in array");
        }

        // Reverse array
        reverseArray(arr);

        System.out.println("Reversed Array: " + Arrays.toString(arr));

        sc.close();
    }
}