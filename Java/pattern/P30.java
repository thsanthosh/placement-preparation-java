/*
==========================================
Question 30 – Hollow Rectangle

Problem:
Given two integers rows and cols, print the
following hollow rectangle pattern.

Sample Input:
5 6

Sample Output:
* * * * * *
*         *
*         *
*         *
* * * * * *
==========================================
*/

import java.util.Scanner;

class P30 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int rows = scan.nextInt();
        int cols = scan.nextInt();
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= cols; j++) {
                if (i == 1 || i == rows || j == 1 || j == cols) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }

        scan.close();
    }
}