/*
==========================================
Question 4

Print Odd Numbers from 1 to N

Problem:
Given an integer N, print all odd numbers from 1 to N.

Sample Input:
10

Sample Output:
1 3 5 7 9
==========================================
*/

import java.util.Scanner;

public class P04 {
    public static void main(String[] args) {
            Scanner scan= new Scanner(System.in);
            int a= scan.nextInt();
            scan.close();
            for(int i=1;i<=a;i++){
                if(i%2 != 0){
                    System.out.println(i);
                }
            }
    }
}
