
/*
==========================================
Question 9 – Reverse a Number

Problem:
Given an integer N, reverse the number.

Sample Input:
12345

Sample Output:
54321
==========================================
*/

import java.util.Scanner;

class P09 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int temp = scan.nextInt();
        scan.close();
        int rev = 0;
        while (temp != 0) {
            int num = temp % 10;
            rev = num + rev * 10;
            temp = temp / 10;
        }
        System.out.println(rev);

    }
}
