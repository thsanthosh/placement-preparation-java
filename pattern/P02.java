/*
2. Inverted Right Triangle

Problem:
Given an integer N, print the following inverted right triangle pattern.

Sample Input:
5

Sample Output:
* * * * *
* * * *
* * *
* *
*
*/

import java.util.Scanner;

public class P02 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        scan.close();
    }
}
