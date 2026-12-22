/*
========================================
Program 15 – Identity Matrix

Problem Statement:
Check whether a matrix is an identity matrix
or not.

Sample Input:
R = 3, C = 3

1 0 0
0 1 0
0 0 1

Sample Output:
Yes

========================================
*/

import java.util.Scanner;

public class P15 {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.println("Enter rows:");
        int n = scan.nextInt();

        System.out.println("Enter columns:");
        int m = scan.nextInt();
        if (n != m) {
            System.out.println("we need equal row and coloum");
            scan.close();
            return;
        }

        int[][] arr = new int[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                arr[i][j] = scan.nextInt();
            }
        }
        boolean flag = true;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (i == j) {
                    if (arr[i][j] != 1) {
                        flag = false;
                    }
                } else if (arr[i][j] != 0) {
                    flag = false;
                }
            }
        }
        if (flag == true) {
            System.out.println("Inverse matrix");
        } else {
            System.out.println("Not Inverse Matrix");
        }

        scan.close();
    }
}
