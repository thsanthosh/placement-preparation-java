/*
8. Hollow Square

Problem:
Given an integer N, print the following hollow square pattern.

Sample Input:
5

Sample Output:
* * * * *
*       *
*       *
*       *
* * * * *
*/

import java.util.Scanner;

public class P08 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        for (int i = 1; i <= n; i++) {
            if (i == n || i == 1) {
                for (int j = 1; j <= n; j++) {
                    System.out.print(" * ");
                }
            } else {
                for (int l = 1; l <= n; l++) {
                    if (l == 1 || l == n) {
                        System.out.print(" * ");
                    } else {
                        System.out.print("   ");
                    }
                }
            }
            System.out.println();
        }
        scan.close();
    }
}
