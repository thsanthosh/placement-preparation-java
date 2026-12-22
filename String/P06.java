/*
6. Toggle Case

Problem Statement:
Given a string S, convert uppercase letters to lowercase
and lowercase letters to uppercase.

Sample Input:
S = "HeLLo"

Sample Output:
hELlO
*/

import java.util.Scanner;

public class P06 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("S = ");
        String str = scan.nextLine();
        scan.close();
        // logic
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (Character.isUpperCase(ch)) {
                ch = Character.toLowerCase(ch);

            } else if (Character.isLowerCase(ch)) {
                ch = Character.toUpperCase(ch);
            }
               System.out.print(ch);
        }
    }
}
