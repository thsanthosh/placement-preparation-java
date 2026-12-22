/*
==========================================
Question 19 – Automorphic Number

Problem:
Given an integer N, check whether it is an
automorphic number or not.

Sample Input:
25

Sample Output:
Yes
==========================================
*/

import java.util.Scanner;

class P19 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();
        scan.close();
        int temp = num;
        int temp2 = num;
        int count = 0;
        while (temp2 > 0) {
            count++;
            temp2 = temp2 / 10;
        }
        int square = (int) Math.pow(temp, 2);
        int result = square % (int) Math.pow(10, count);
        if (result == num) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }
}
