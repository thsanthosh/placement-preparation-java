/*
==========================================
Question 8 – Hollow Square

Sample Input:
5

Sample Output:
* * * * *
*       *
*       *
*       *
* * * * *
==========================================
*/

import java.util.Scanner;

class P08 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        for (int i = 1; i <= n; i++) {
            if (i == 1 || i == n) {
                for (int j = 1; j <= n; j++) {
                    System.out.print("*");
                }
            } else {
                for (int k = 1; k <= n; k++) {
                    if (k == 1 || k == n) {
                        System.out.print("*");
                    } else {
                        System.out.print(" ");
                    }
                }
            }
            System.out.println();
        }

        scan.close();
    }
}