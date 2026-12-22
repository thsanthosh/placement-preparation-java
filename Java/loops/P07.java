/*
==========================================
Question 7 – Factorial

Problem:
Given an integer N, find the factorial of N.

Sample Input:
5

Sample Output:
120
==========================================
*/
import java.util.Scanner;
class P07{
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n= scan.nextInt();
        scan.close();
        int fact=1;
        for(int i=1;i<=n;i++){
            fact*=i;
        }
        System.out.println(fact);

    }
}