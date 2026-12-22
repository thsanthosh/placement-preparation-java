/*
==========================================
Question 31 – Cross Pattern

Sample Input:
5

Sample Output:
*       *
  *   *
    *
  *   *
*       *
==========================================
*/

import java.util.Scanner;

class P31 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int n = scan.nextInt();
        int range = n;
        int gab = 0;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= gab; j++) {
                System.out.print("  ");
            }
            for (int k = 1; k <= range; k++) {
                if (k == 1 || k == range) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            if (i < (n / 2) + 1) {
                gab++;
                range -= 2;
            } else {
                gab--;
                range += 2;
            }
            System.out.println();
        }
        scan.close();
    }
}