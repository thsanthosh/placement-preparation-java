/*
==========================================
Question 4 – Count Vowels in a String

Problem Statement:
Given a string S, count the total number of vowels
in the string.

Sample Input:
hello

Sample Output:
2
==========================================
*/

import java.util.Scanner;

class P04 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String s = scan.nextLine();
        char[] arr = s.toCharArray();
        int vol = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 'a' || arr[i] == 'e' || arr[i] == 'i' || arr[i] == 'o' || arr[i] == 'u' || arr[i] == 'A'
                    || arr[i] == 'E' || arr[i] == 'I' || arr[i] == 'O' || arr[i] == 'U') {
                vol++;

            }
        }
        System.out.println(vol);
        scan.close();
    }
}