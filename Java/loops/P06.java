/*
==========================================
Question 6

Print Sum of Even Numbers from 1 to N

Problem:
Given an integer N, print the sum of all even numbers from 1 to N.

Sample Input:
10

Sample Output:
30
==========================================
*/

import java.util.Scanner;

public class P06 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int a = scan.nextInt();
         scan.close();
        int sum = 0;
        for (int i = 1; i <= a; i++) {
            if (i % 2 == 0) {
                sum += i;
            }
        }
        System.out.println(sum);
    }
}
