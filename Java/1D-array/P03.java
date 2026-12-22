/*
3. Sum of All Elements

Problem Statement:
Given an array of integers,
find the sum of all elements in the array.

Sample Input:
N = 5
Array = [1, 2, 3, 4, 5]

Sample Output:
15
*/

import java.util.Scanner;

public class P03 {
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
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += arr[i];

        }
        System.out.println("The Sum of all element in the array is : " + sum);
    }

}
