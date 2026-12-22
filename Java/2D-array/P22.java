/*
========================================
Program 22 – Row with Maximum Sum

Problem Statement:
Given a matrix, find the row that has the
maximum sum and print its row number and sum.

Sample Input:
R = 3, C = 3

1 2 3
4 5 6
7 8 9

Sample Output:
Row with Maximum Sum: 3
Maximum Sum: 24
========================================
*/

import java.util.Scanner;

public class P22 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter rows: ");
        int n = scan.nextInt();

        System.out.print("Enter columns: ");
        int m = scan.nextInt();

        int[][] arr = new int[n][m];

        // Read matrix
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                arr[i][j] = scan.nextInt();
            }
        }
        int result = 0;
        int sum = 0;
        for (int i = 0; i < n; i++) {
            int rs = 0;
            for (int j = 0; j < m; j++) {
                rs = rs + arr[i][j];
            }
            if (rs > sum) {
                sum=rs;
                result = i + 1;

            }

        }
        System.out.println(result);

        scan.close();
    }
}
