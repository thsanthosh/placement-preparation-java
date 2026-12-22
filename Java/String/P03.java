
/*
3. Check Palindrome

Problem Statement:
Given a string S, check whether it is a palindrome or not.

Sample Input:
S = "madam"

Sample Output:
Yes
*/

import java.util.Scanner;

public class P03 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("S = ");
        String str = scan.nextLine();
        scan.close();
        // logic
        char[] cha = str.toCharArray();
        int first = 0;
        int last = cha.length - 1;
        while (first < last) {
            char temp = cha[first];
            cha[first] = cha[last];
            cha[last] = temp;
            first++;
            last--;
        }
        String reverse = new String(cha);
        if (reverse.equals(str)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }

    }

}
