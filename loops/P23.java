
/*
==========================================
Question 23

Neon Number

Problem:
Given an integer N, check whether the given number is a Neon Number or not.

Sample Input:
9

Sample Output:
Yes
==========================================
*/
import java.util.Scanner;

public class P23 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        scan.close();
        int num = scan.nextInt();
        int sum = 0;
        int square = (int) Math.pow(num, 2);
        while (square > 0) {
            int div = square / 10;
            int rem = square % 10;
            sum += rem;
            square = div;
        }
        if (num == sum) {
            System.out.println("Neon Numberr");
        } else {
            System.out.println("Not a Neon Number");
        }
    }

}
