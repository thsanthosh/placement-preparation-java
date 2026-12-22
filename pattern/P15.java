/*
==========================================
Question 15 – Inverted Hollow Triangle

Problem:
Given an integer N, print the following inverted
hollow triangle pattern.

Sample Input:
5

Sample Output:
* * * * * * * * *
  *           *
    *       *
      *   *
        *
==========================================
*/

import java.util.Scanner;

class P15 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int outgab = 0;
        int count = 0;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= outgab; j++) {
                System.out.print(" ");
            }
            outgab++;
            for (int k = n + (n - 1); k >= i + count; k--) {
                if (i == 1) {
                    System.out.print("*");
                } else if (k == n + (n - 1) || k == i + count) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            count++;
            System.out.println();
        }
        scan.close();
    }
}