
/*
==========================================
Question 5

Print Sum from 1 to N

Problem:
Given an integer N, print the sum of numbers from 1 to N.

Sample Input:
5

Sample Output:
15
==========================================
*/
import java.util.*;

public class P05 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int a = scan.nextInt();
        scan.close();
        int sum = 0;
        for (int i = 1; i <= a; i++) {
            sum += i;
        }
        System.out.println(sum);
    }
}
