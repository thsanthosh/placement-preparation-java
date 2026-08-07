/*
==========================================
Question 19

Print Fibonacci Series

Problem:
Given an integer N, print the first N terms of the Fibonacci Series.

Sample Input:
7

Sample Output:
0 1 1 2 3 5 8
==========================================
*/
import java.util.Scanner;
public class P19 {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int first=0;
        int second=1;
        int range=scan.nextInt();
        scan.close();
        System.out.print(first+" ");
        System.out.print(second+" ");

        for(int i=3;i<=range;i++){
            int next=first+second;
            first=second;
            second=next;
            System.out.print(next+" ");
        }
        scan.close();
    }  
}
