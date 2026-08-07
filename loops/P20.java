
/*
==========================================
Question 20

Palindrome Number using Reverse

Problem:
Given an integer N, check whether the given number is a Palindrome using reverse logic.

Sample Input:
121

Sample Output:
Palindrome
==========================================
*/
import java.util.Scanner;

public class P20 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();
        scan.close();
        int temp = num;
        int rev = 0;
        while (num > 0) {
            int div = num / 10;
            int rem = num % 10;
            rev = (rev * 10) + rem;
            num = div;
        }
        if (temp == rev) {
            System.out.println("Palindrome");

        } else {
            System.out.println(" not Palindrome");

        }
    }
}
