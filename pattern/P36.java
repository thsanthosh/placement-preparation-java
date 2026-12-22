/*
==========================================
Question 36 – Right Arrow

Sample Input:
9

Sample Output:
    *
     *
      *
       *
*********
       *
      *
     *
    *

==========================================
*/

import java.util.Scanner;

class P36 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int n = scan.nextInt();
        int gab = n / 2;
        for (int i = 1; i <= n; i++) {
            if (i == n / 2 + 1) {
                for (int j = 1; j <= n; j++) {
                    System.out.print("* ");
                }
            } else {
                for (int j = 1; j <= gab; j++) {
                    System.out.print("  ");
                }
                System.out.print("* ");
            }
            if (i <= n / 2) {
                gab++;
            } else {
                gab--;
            }
            System.out.println();
        }
        scan.close();
    }
}