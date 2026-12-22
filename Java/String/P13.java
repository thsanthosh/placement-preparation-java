/*
========================================
Question 13 – Count Frequency of Each Character

Problem Statement:
Write a Java program to count the frequency
of each character in a given string.
Print each distinct character and its frequency
in the order of its first occurrence.

Sample Input:
S = "banana"

Sample Output:
b = 1
a = 3
n = 2
========================================
*/

import java.util.Scanner;

public class P13 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("S = ");
        String str = scan.nextLine();
        int[] arr = new int[26];
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            arr[c - 'a']++;

        }
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            int val = c - 'a';
            if (arr[val] > 0)
                System.out.println(c + " = " + arr[val]);
            arr[val] = 0;
        }

        scan.close();
    }
}
