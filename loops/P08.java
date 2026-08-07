
/*
==========================================
Question 8

Print Multiplication Table

Problem:
Given an integer N, print the multiplication table of N from 1 to 10.

Sample Input:
3

Sample Output:
3 6 9 12 15 18 21 24 27 30
==========================================
*/
import java.util.*;

public class P08 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int a = scan.nextInt();
         scan.close();
        for (int i = 1; i <= 10; i++) {
            System.out.println(a * i);
        }
    }

}
