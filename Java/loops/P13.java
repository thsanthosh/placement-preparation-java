
/*
==========================================
Question 13 – Palindrome Number

Problem:
Given an integer N, check whether it is a palindrome number or not.

Sample Input:
121

Sample Output:
Yes
==========================================
*/

import java.util.Scanner;

class P13 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();
        int temp=num;
        scan.close();
        int rev = 0;
        while (num > 0) {
            int div = num % 10;
            rev = div + rev * 10;
            num = num / 10;
        }
        if (temp >= 0 && rev == temp) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }

    }
}
