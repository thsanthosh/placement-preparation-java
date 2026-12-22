
/*
========================================
Program 9 – Matrix Multiplication

Problem Statement:
Multiply two matrices and print the result.

Sample Input:

A (2x3):
1 2 3
4 5 6

B (3x2):
7 8
9 10
11 12

Sample Output:
58 64
139 154
========================================
*/

import java.util.Scanner;

public class P09 {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        // Read dimensions of Matrix A
        System.out.print("Enter rows and columns of A: ");
        int r1 = scan.nextInt();
        int c1 = scan.nextInt();

        // Read dimensions of Matrix B
        System.out.print("Enter rows and columns of B: ");
        int r2 = scan.nextInt();
        int c2 = scan.nextInt();

        // Check multiplication condition
        if (c1 != r2) {
            System.out.println("Matrix multiplication not possible");
            scan.close();
            return;
        }

        int[][] A = new int[r1][c1];
        int[][] B = new int[r2][c2];
        int[][] result = new int[r1][c2];

        // Read Matrix A
        System.out.println("Enter Matrix A:");
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c1; j++) {
                A[i][j] = scan.nextInt();
            }
        }

        // Read Matrix B
        System.out.println("Enter Matrix B:");
        for (int i = 0; i < r2; i++) {
            for (int j = 0; j < c2; j++) {
                B[i][j] = scan.nextInt();
            }
        }

        // Matrix Multiplication
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c2; j++) {

                for (int k = 0; k < c1; k++) {
                    result[i][j] += A[i][k] * B[k][j];
                }
            }
        }

        // Print Resultant Matrix
        System.out.println("Resultant Matrix:");

        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c2; j++) {
                System.out.print(result[i][j] + " ");
            }
            System.out.println();
        }

        scan.close();
    }
}
