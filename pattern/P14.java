/*
==========================================
Question 14 – Hollow Triangle

Sample Input:
5

Sample Output:
        *
      *   *
    *       *
  *           *
* * * * * * * * *
==========================================
*/

import java.util.Scanner;

class P14 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int outgab = n - 1;
        int count = 0;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= outgab; j++) {
                System.out.print(" ");
            }
            outgab--;
            for (int k = 1; k <= i + count; k++) {
                if (i == 5) {
                    System.out.print("*");
                } else if (k == 1 || k == i + count) {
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