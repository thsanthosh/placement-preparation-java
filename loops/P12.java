/*
==========================================
Question 12

Sum of Digits

Problem:
Given an integer N, print the sum of all digits in the given number.

Sample Input:
12345

Sample Output:
15
==========================================
*/
import java.util.*;
public class P12 {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int num=scan.nextInt();
        scan.close();
        int sum=0;
        while(num>0){
            int div=num/10;
            int rem=num%10;
            sum=rem+sum;
            num=div;
            
        }
        System.out.println(sum);
    }
    
}
