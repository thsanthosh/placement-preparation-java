/*
==========================================
Question 18 – Perfect Number

Problem:
Given an integer N, check whether it is a
perfect number or not.

Sample Input:
6

Sample Output:
Yes
==========================================
*/

import java.util.Scanner;

class P18 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();
        scan.close();
        int sum = 0;
        for (int i = 1; i < num; i++) {
            if (num % i == 0) {
                sum = sum + i;
            }
        }
        if (sum == num) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }
}