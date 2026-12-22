
/*
==========================================
Question 2

Print N to 1

Problem:
Given an integer N, print numbers from N to 1.

Sample Input:
5

Sample Output:
5 4 3 2 1
==========================================
*/
import java.util.*;

public class P02 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int a = scan.nextInt();
        for (int i = a; i >= 1; i--) {
            System.out.println(i);
        }
        scan.close();

    }
}