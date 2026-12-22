
/*
========================================
Program 7 – Matrix Transpose

Problem Statement:
Find and print the transpose of the matrix.

Sample Input:
R = 2, C = 3
1 2 3
4 5 6

Sample Output:
1 4
2 5
3 6
========================================
*/

import java.util.Scanner;

public class P07 {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.println("Enter the Length of row");
        int n = scan.nextInt();
        System.out.println("Enter the length of coloums");
        int m = scan.nextInt();
        if (n <= 0 || m <= 0) {
            System.out.println("Enter the valid range of n and m");
            scan.close();
            return;
        }
        int[][] arr = new int[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                arr[i][j] = scan.nextInt();
            }
        }
        int[][] trans = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                trans[i][j] = arr[j][i];
            }
        }
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(trans[i][j] + " ");
            }
            System.out.println();
        }
        scan.close();
    }
}
