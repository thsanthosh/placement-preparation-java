/*
==========================================
Question 17 – Prime Numbers in Range

Problem:
Given two integers L and R, print all prime
numbers in the range L to R.

Sample Input:
10 20

Sample Output:
11 13 17 19
==========================================
*/

import java.util.Scanner;

class P17 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int first = scan.nextInt();
        int second = scan.nextInt();
        scan.close();
        for (int i = first; i <= second; i++) {
            int count = 0;
            for (int j = 1; j <= i; j++) {
                if (i % j == 0) {
                    count++;
                }
            }
            if (count == 2) {
                System.out.print(i + " ");
            }
        }
    }
}