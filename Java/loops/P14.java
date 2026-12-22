/*
==========================================
Question 14 – Armstrong Number

Problem:
Given an integer N, check whether it is an Armstrong
number or not.

Sample Input:
153

Sample Output:
Yes
==========================================
*/

import java.util.Scanner;

class P14 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();
        scan.close();
        int temp1 = num;
        int temp2 = num;
        int count = 0;
        int result = 0;
        while (temp1 > 0) {
            count++;
            temp1 = temp1 / 10;
        }
        while (temp2 > 0) {
            int mod = temp2 % 10;
            result = result + (int) Math.pow(mod, count);
            temp2 = temp2 / 10;
        }
        if (result == num) {
            System.out.println("Armstrong Number");
        } else {
            System.out.println("Not Armstrong Number");
        }

    }
}
