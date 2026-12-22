/*
==========================================
Question 16 – Prime Number

Problem:
Given an integer N, check whether it is a prime
number or not.

Sample Input:
17

Sample Output:
Yes
==========================================
*/

import java.util.Scanner;

class P16 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();
        scan.close();
        int count = 0;
        for (int i = 1; i <= num; i++) {
            if (num % i == 0) {
                count++;
            }
        }
        if (count == 2) {
            System.out.println("Prime Number");
        } else {
            System.out.println("Not a Prime Number");
        }
    }
}