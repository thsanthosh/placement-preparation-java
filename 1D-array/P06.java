/*
6. Second Largest Element

Problem Statement:
Given an array of integers,
find the second largest element in the array.

Sample Input:
N = 5
Array = [10, 20, 4, 45, 99]

Sample Output:
45
*/

import java.util.Scanner;

public class P06 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter the length of array :");
        int n = scan.nextInt();
        if (n <= 0) {
            System.out.println("Enter the valid array length ");
            scan.close();
            return;
        }
        if (n < 2) {
            System.out.println("Enter the array size atleast 2");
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
        int large = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        boolean found = false;
        for (int i = 0; i < n; i++) {
            if (large < arr[i]) {
                second = large;
                found = true;
                large = arr[i];
            } else if (second < arr[i] && large != arr[i]) {
                second = arr[i];
                found = true;
            }
        }
        if (found == true) {
            System.out.println("The second Largest element in the array is " + second);
        } else
            System.out.println("there is no second large element");

    }
}
