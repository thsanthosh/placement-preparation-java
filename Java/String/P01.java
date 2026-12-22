/*
==========================================
Question 1 – Length of String

Problem Statement:
Given a string S, find the length of the string.

Sample Input:
S = "hello"

Sample Output:
5
==========================================
*/

import java.util.Scanner;

class P01 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String s=scan.nextLine();
        System.out.println(s.length());


        scan.close();
    }
}