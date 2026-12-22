/*
==========================================
Question 27 – Butterfly Pattern

Sample Input:
5

Sample Output:
*                 *
* *             * *
* * *         * * *
* * * *     * * * *
* * * * * * * * * *
* * * *     * * * *
* * *         * * *
* *             * *
*                 *
==========================================
*/

import java.util.Scanner;

class P27 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int num = 1;
        int count = 1;
        for (int i = 1; i <= n + (n - 1); i++) {
            for (int j = 1; j <= num; j++) {
                System.out.print("* ");
            }
            int gab = (n + (n - 1)) - count;
            for (int k = 1; k <= gab; k++) {
                System.out.print("  ");
            }
            for (int l = 1; l <= num; l++) {
                System.out.print("* ");
            }
            if (i < n) {
                num++;
                count += 2;
            } else {
                num--;
                count -= 2;
            }
            System.out.println();
        }

        scan.close();
    }
}