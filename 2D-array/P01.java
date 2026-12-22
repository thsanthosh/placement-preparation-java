/*
========================================
Program 1 – Matrix Input & Output

Problem Statement:
Read a 2D array of size R x C and print it.

Sample Input:
R = 3, C = 3
1 2 3
4 5 6
7 8 9

Sample Output:
1 2 3
4 5 6
7 8 9
========================================
*/

import java.util.Scanner;

public class P01 {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.println("Enter rows:");
        int n = scan.nextInt();

        System.out.println("Enter columns:");
        int m = scan.nextInt();

        int[][] arr = new int[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                arr[i][j] = scan.nextInt();
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

        scan.close();
    }
}
