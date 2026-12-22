/*
==========================================
Question 2 – Inverted Right Triangle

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

class P02 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = n; j >= i; j--) {
                System.out.print("*");
            }
            System.out.println();
        }

        scan.close();
    }
}
