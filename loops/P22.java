
/*
==========================================
Question 22

Automorphic Number

Problem:
Given an integer N, check whether the given number is an Automorphic Number or not.

Sample Input:
25

Sample Output:
Yes
==========================================
*/
import java.util.Scanner;

public class P22 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();
        scan.close();
        int temp = num;
        int div1 = 1;
        while (num > 0) {
            int div = num / 10;
            div1 = div1 * 10;
            num = div;
        }
        int square = (int) Math.pow(temp, 2);
        int check = square % div1;
        if (check == temp) {
            System.out.println("yes");
        } else {
            System.out.println("no");
        }
    }

}
