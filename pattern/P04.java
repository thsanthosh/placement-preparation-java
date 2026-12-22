/*
==========================================
Question 4 – Inverted Left Triangle

Sample Input:
5

Sample Output:
* * * * *
  * * * *
    * * *
      * *
        *
==========================================
*/

import java.util.Scanner;

class P04 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int gap = 0;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= gap; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= n - gap; k++) {
                System.out.print("*");
            }
            gap++;
            System.out.println();
        }

        scan.close();
    }
}