/*
==========================================
Question 34 – Diamond (Numbers)

Problem:
Given an integer N, print the following number diamond pattern.
Each row contains numbers in decreasing order up to 1,
then increasing order.

Sample Input:
5

Sample Output:
    1
   212
  32123
   212
    1
==========================================
*/

import java.util.Scanner;

class P34 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int n = scan.nextInt();
        int gab = n - ((n / 2) + 1);
        int range = 1;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= gab; j++) {
                System.out.print(" ");
            }
            int num = range / 2 + 1;
            for (int k = 1; k <= range; k++) {
                System.out.print(num);
                if (k <= (range / 2)) {
                    num--;
                } else {
                    num++;
                }
            }
            if (i < (n / 2 + 1)) {
                gab--;
                range += 2;
            } else {
                gab++;
                range -= 2;
            }
            System.out.println();
        }
        scan.close();
    }
}