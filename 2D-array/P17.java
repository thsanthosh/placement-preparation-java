/*
========================================
Program 17 – Sparse Matrix

Problem Statement:
Count the number of zero elements in the
given matrix.

Sample Input:
R = 3, C = 3

0 0 3
0 5 0
7 0 0

Sample Output:
6

========================================
*/

import java.util.Scanner;

public class P17 {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.println("Enter rows:");
        int n = scan.nextInt();

        System.out.println("Enter columns:");
        int m = scan.nextInt();
        if (n < 0 || m < 0) {
            System.out.println("invalid row and colums");
            scan.close();
            return;
        }

        int[][] arr = new int[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                arr[i][j] = scan.nextInt();
            }
        }
        int count = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (arr[i][j] == 0) {
                    count++;
                }
            }
        }
        System.out.println(count);
        scan.close();
    }
}
