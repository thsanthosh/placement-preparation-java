/*
10. Remove Duplicates (Sorted Array)

Write a Java program to remove duplicate elements
from a sorted integer array and print the array
with unique elements only.

Sample Input:

N = 7

Array = [1, 1, 2, 2, 3, 4, 4]

Expected Output:

[1, 2, 3, 4]
*/

import java.util.Scanner;

public class P10 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter the length of array :");
        int n = scan.nextInt();
        if (n <= 0) {
            System.out.println("Enter the vaild array length ");
            scan.close();
            return;
        }
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter the array value :");
            arr[i] = scan.nextInt();
        }
        scan.close();
        // logic
        int k = 1;
        for (int i = 1; i < n; i++) {
            if (arr[i] != arr[i - 1]) {
                arr[k] = arr[i];
                k++;
            }
        }
        for (int i = 0; i < k; i++) {
            System.out.print(arr[i] + " ");

        }
    }

}
