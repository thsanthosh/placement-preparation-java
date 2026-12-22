/*
========================================
Program 13 – Upper Triangle

Problem Statement:
Print the elements in the upper triangle
of the matrix (excluding diagonal).

Sample Input:
R = 3, C = 3

1 2 3
4 5 6
7 8 9

Sample Output:
2 3 6
========================================
*/

import java.util.Scanner;

public class P13 {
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

        for (int i = 0; i < r - 1; i++) {
            for (int j = i + 1; j < c; j++) {
                System.out.print(arr[i][j] + " ");
            }
        }

        scan.close();
    }
}