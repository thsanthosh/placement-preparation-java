/*
========================================
Question 14 – Remove a Specific Character

Problem Statement:
Write a Java program to remove all occurrences
of a given character from a string.

Sample Input:
S = "programming"
Character = 'm'

Sample Output:
prograing
========================================
*/

import java.util.Scanner;

public class P14 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("S = ");
        String str = scan.nextLine();

        System.out.print("Character = ");
        char ch = scan.next().charAt(0);

        str = str.replace(ch + "", "");

        System.out.println(str);

        scan.close();
    }
}