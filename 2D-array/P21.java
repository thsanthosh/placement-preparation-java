/*
========================================
Program 21 – Rotate Matrix 90° Anti-Clockwise

Problem Statement:
Rotate the matrix by 90 degrees anti-clockwise
and print the result.

Sample Input:
R = 3, C = 3

1 2 3
4 5 6
7 8 9

Sample Output:
3 6 9
2 5 8
1 4 7

========================================
*/

import java.util.Scanner;

public class P21 {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.println("Enter the Length of row");
        int n = scan.nextInt();

        System.out.println("Enter the length of columns");
        int m = scan.nextInt();

        if (n <= 0 || m <= 0) {
            System.out.println("Not valid n or m");
            scan.close();
            return;
        }

        int[][] arr = new int[n][m];
        int[][] arr1 = new int[m][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                arr[i][j] = scan.nextInt();
            }
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                arr1[m - 1 - j][i] = arr[i][j];
            }
        }
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(arr1[i][j] + " ");
            }
            System.out.println();
        }

        scan.close();
    }
}