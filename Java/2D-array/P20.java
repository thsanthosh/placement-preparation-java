/*
========================================
Program 20 – Rotate Matrix 90° Clockwise

Problem Statement:
Rotate the matrix by 90 degrees clockwise
and print the result.

Sample Input:
R = 3, C = 3

1 2 3
4 5 6
7 8 9

Sample Output:
7 4 1
8 5 2
9 6 3

========================================
*/

import java.util.Scanner;

public class P20 {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the Length of row");
        int n = scan.nextInt();
        System.out.println("Enter the length of coloums");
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
        int k = n - 1;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                arr1[j][k] = arr[i][j];
            }
            k--;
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
