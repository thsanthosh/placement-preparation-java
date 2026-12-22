/*
========================================
Program 2 – Find Minimum Element

Problem Statement:
Given an array of integers, find the
minimum element in the array.

Sample Input:
N = 5
Array = [3, 7, 2, 9, 5]

Sample Output:
2
========================================
*/

import java.util.Scanner;

public class P02 {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        if (n <= 0) {
            System.out.println("length not valid");
            scan.close();
            return;
        }
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = scan.nextInt();
        }
        int min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (min > arr[i]) {
                min = arr[i];
            }
        }
        System.out.println(min);

        scan.close();
    }
}