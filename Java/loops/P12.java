
/*
==========================================
Question 12 – Product of Digits

Problem:
Given an integer N, find the product of its digits.

Sample Input:
1234

Sample Output:
24
==========================================
*/

import java.util.Scanner;

class P12 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int temp = scan.nextInt();
        temp = Math.abs(temp);
        scan.close();
        int mut = 1;
        if (temp == 0) {
            mut = 0;
        }
        while (temp != 0) {
            int num = temp % 10;
            mut = mut * num;
            temp = temp / 10;
        }
        System.out.println(mut);

    }
}
