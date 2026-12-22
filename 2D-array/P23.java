/*
========================================
Program 23 – Column with Maximum Sum

Problem Statement:
Given a matrix, find the column that has the
maximum sum and print its column number and sum.

Sample Input:
R = 3, C = 3

1 2 3
4 5 6
7 8 9

Sample Output:
Column with Maximum Sum: 3
Maximum Sum: 18
========================================
*/

import java.util.Scanner;

public class P23 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter rows: ");
        int n = scan.nextInt();

        System.out.print("Enter columns: ");
        int m = scan.nextInt();

        int[][] arr = new int[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                arr[i][j] = scan.nextInt();
            }
        }
        int result = 0;
        int sum = 0;
        for (int i = 0; i < m; i++) {
            int rs = 0;
            for (int j = 0; j < n; j++) {
                rs = rs + arr[j][i];
            }
            if (rs > sum) {
                sum = rs;
                result = i + 1;

            }

        }
        System.out.println(result);
        scan.close();
    }
}