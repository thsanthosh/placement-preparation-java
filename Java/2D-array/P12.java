/*
========================================
Program 12 – Boundary Traversal

Problem Statement:
Print the boundary elements of the matrix
in order.

Sample Input:
R = 3, C = 4

1  2  3  4
5  6  7  8
9  10 11 12

Sample Output:
1 2 3 4 8 12 11 10 9 5

========================================
*/
import java.util.Scanner;

public class P12{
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

        // Read matrix
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                arr[i][j] = scan.nextInt();
            }
        }

        // First row: Left to Right
        for (int j = 0; j < c; j++) {
            System.out.print(arr[0][j] + " ");
        }

        // Last column: Top to Bottom
        for (int i = 1; i < r; i++) {
            System.out.print(arr[i][c - 1] + " ");
        }

        // Last row: Right to Left
        if (r > 1) {
            for (int j = c - 2; j >= 0; j--) {
                System.out.print(arr[r - 1][j] + " ");
            }
        }

        // First column: Bottom to Top
        if (c > 1) {
            for (int i = r - 2; i > 0; i--) {
                System.out.print(arr[i][0] + " ");
            }
        }

        scan.close();
    }
}