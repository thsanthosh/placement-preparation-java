/*
========================================
Question 15 – Find the Largest Word in a String

Problem Statement:
Write a Java program to find the longest word
in a given sentence.

If multiple words have the same maximum length,
print the first occurring word.

Sample Input:
S = "Java is a programming language"

Sample Output:
programming
========================================
*/

import java.util.Scanner;

public class P15 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("S = ");
        String str = scan.nextLine();
        String[] arr = str.split("\\s+");
        int max = arr[0].length();
        String strr = "";
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].length() > max) {
                max = arr[i].length();
            }
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].length() == max) {
                strr = arr[i];
                break;
            }
        }
        System.out.println(strr);

        scan.close();
    }
}