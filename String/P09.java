
/*
9. Check Anagram

Problem Statement:
Given two strings S1 and S2, check whether
they are anagrams of each other.

Sample Input:
S1 = "listen"
S2 = "silent"

Sample Output:
Yes
*/

import java.util.Scanner;

public class P09 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int[] arr = new int[26];
        String s1 = scan.nextLine();
        String s2 = scan.nextLine();
        for (int i = 0; i < s1.length(); i++) {
            char c = s1.charAt(i);
            arr[c - 'a']++;
        }
        for (int i = 0; i < s2.length(); i++) {
            char c = s2.charAt(i);
            arr[c - 'a']--;
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                System.out.println("No");
                return;
            }
        }
        System.out.println("Yes ");
    }
}
