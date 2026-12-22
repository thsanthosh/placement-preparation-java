/*
==========================================
Question 20 – Neon Number

Problem:
Given an integer N, check whether it is a
neon number or not.

Sample Input:
9

Sample Output:
Yes
==========================================
*/

import java.util.Scanner;

class P20 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();
        scan.close();
        int square = (int) Math.pow(num, 2);
        int sum = 0;
        while (square > 0) {
            int mod = square % 10;
            sum = sum + mod;
            square = square / 10;
        }
        if (sum == num) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }
}
