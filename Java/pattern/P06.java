/*
==========================================
Question 6 – Inverted Pyramid

Sample Input:
5

Sample Output:
* * * * * * * * *
  * * * * * * *
    * * * * *
      * * *
        *
==========================================
*/

import java.util.Scanner;

class P06 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int n = scan.nextInt();
        int gap = 0;
        int last = n + (n - 1);
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= gap; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= last - (2 * gap); k++) {
                System.out.print("*");
            }
            gap++;
            System.out.println();
        }

        scan.close();
    }
}