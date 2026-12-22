/*
==========================================
Question 5 – Full Pyramid

Sample Input:
5

Sample Output:
        *
      * * *
    * * * * *
  * * * * * * *
* * * * * * * * *
==========================================
*/

import java.util.Scanner;

class P05 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int gap = n - 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= gap; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= 2 * i - 1; k++) {
                System.out.print("* ");
            }
            gap--;
            System.out.println();
        }
        scan.close();
    }
}
