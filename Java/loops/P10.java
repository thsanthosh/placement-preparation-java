
/*
==========================================
Question 10 – Count Digits

Problem:
Given an integer N, find the number of digits in N.

Sample Input:
12345

Sample Output:
5
==========================================
*/

import java.util.Scanner;

class P10 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int temp = scan.nextInt();
        temp = Math.abs(temp);
        scan.close();
        int count = 0;
        if (temp == 0) {
            count = 1;
        }
        while (temp != 0) {
            count++;
            temp = temp / 10;
        }
        System.out.println(count);

    }
}
