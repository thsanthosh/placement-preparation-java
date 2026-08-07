/*
==========================================
Question 7

Print Sum of Odd Numbers from 1 to N

Problem:
Given an integer N, print the sum of all odd numbers from 1 to N.

Sample Input:
10

Sample Output:
25
==========================================
*/
import java.util.*;
public class P07 {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int a =scan.nextInt();
        int sum=0;
        for(int i=1;i<=a;i++){
            if(i%2!=0){
                sum+=i;
            }
        }
        System.out.println(sum);
        scan.close();
    }
}
