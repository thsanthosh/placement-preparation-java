/*
==========================================
Question 2 – Reverse a String

Problem Statement:
Given a string S, reverse the string and print it.

Sample Input:
S = "hello"

Sample Output:
olleh
==========================================
*/

import java.util.Scanner;

class P02 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String s = scan.nextLine();
        char[] arr = s.toCharArray();
        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.print(arr[i]);
        }
        System.out.println();

        scan.close();
    }
}
