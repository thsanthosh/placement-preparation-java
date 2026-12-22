/*
==========================================
Question 15 – Strong Number

Problem:
Given an integer N, check whether it is a strong
number or not.

Sample Input:
145

Sample Output:
Yes
==========================================
*/

import java.util.Scanner;

class P15 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();
        scan.close();
        int temp = num;
        int fact = 1;
        int sum = 0;
        while (num > 0) {
            int mod = num % 10;
            for (int i = 1; i <= mod; i++) {
                fact = i * fact;
            }

            sum = sum + fact;
            fact = 1;
            num = num / 10;
        }
        if (sum == temp) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }

    }
}