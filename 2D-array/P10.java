/*
========================================
Program 10 – Sum of Main Diagonal Elements

Problem Statement:
Given a square matrix of size N x N,
find the sum of its main diagonal elements.

Sample Input:
N = 3

1 2 3
4 5 6
7 8 9

Sample Output:
Main Diagonal Sum = 15

========================================
*/

import java.util.Scanner;

public class P10 {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        if (n <= 0) {
            System.out.println("in valid length of array");
            scan.close();
            return;
        }
        int[][] arr = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = scan.nextInt();
            }
        }
        int sum = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j) {
                    sum += arr[i][j];
                }
            }
        }
        System.out.println(sum);
        scan.close();

    }
}