/*
==========================================
Question 10

Reverse a Number

Problem:
Given an integer N, print the reverse of the given number.

Sample Input:
12345

Sample Output:
54321
==========================================
*/
import java.util.*;
public class P10 {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int num=scan.nextInt();
        scan.close();
        int reverse=0;
        while(num>0){
            int div=num/10;
            int rem=num%10;
            reverse=(reverse*10)+rem;
            num=div;
            
        }
        System.out.println(reverse);

        
    }
    
}
