
/*
==========================================
Question 8 – Fibonacci Series

Problem:
Given an integer N, print the Fibonacci series up to N terms.

Sample Input:
7

Sample Output:
0 1 1 2 3 5 8
==========================================
*/

import java.util.Scanner;

class P08 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        scan.close();
        int first = 0;
        int second = 1;
        if (n >= 1) {
            System.out.print(first + " ");
        }
        if (n >= 2)
            System.out.print(second + " ");
        for (int i = 3; i <= n; i++) {
            int third = first + second;
            System.out.print(third + " ");
            first = second;
            second = third;
        }

    }
}
