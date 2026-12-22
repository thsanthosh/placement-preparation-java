/*
========================================
Program 24 – Saddle Point

Problem Statement:
Given a matrix, find the saddle point.

A saddle point is an element that is:
- Minimum in its row.
- Maximum in its column.

Print the saddle point if it exists.
Otherwise, print "No Saddle Point".

Sample Input:
R = 3, C = 3

1  2  3
4  5  6
7  8  9

Sample Output:
Saddle Point: 7
========================================
*/

import java.util.Scanner;

public class P24 {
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

        boolean found = false;

        for (int i = 0; i < n; i++) {

            int temp = Integer.MAX_VALUE;
            int index = 0;

            // Find minimum element in the row
            for (int j = 0; j < m; j++) {
                if (temp > arr[i][j]) {
                    temp = arr[i][j];
                    index = j;
                }
            }

            // Check maximum in the same column
            boolean isSaddle = true;

            for (int k = 0; k < n; k++) {
                if (temp < arr[k][index]) {
                    isSaddle = false;
                    break;
                }
            }

            if (isSaddle) {
                System.out.println("Saddle Point: " + temp);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No Saddle Point");
        }

        scan.close();
    }
}
