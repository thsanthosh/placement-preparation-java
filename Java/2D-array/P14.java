/*
========================================
Program 14 – Lower Triangle

Problem Statement:
Print the elements in the lower triangle
of the matrix (excluding diagonal).

Sample Input:
R = 3, C = 3

1 2 3
4 5 6
7 8 9

Sample Output:
4 7 8
========================================
*/

import java.util.Scanner;

public class P14 {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int r = scan.nextInt();
        int c = scan.nextInt();

        if (r <= 0 || c <= 0) {
            System.out.println("Invalid matrix size");
            scan.close();
            return;
        }

        int[][] arr = new int[r][c];

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                arr[i][j] = scan.nextInt();
            }
        }

        for (int i = 1; i < r; i++) {
            for (int j = 0; j < i && j < c; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

        scan.close();
    }
}