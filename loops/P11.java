/*
==========================================
Question 11

Palindrome Number

Problem:
Given an integer N, check whether the given number is a Palindrome or not.

Sample Input:
121

Sample Output:
Palindrome
==========================================
*/
import java.util.*;
public class P11 {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int num=scan.nextInt();
        scan.close();
        int temp=num;
        int reverse=0;
        while(num>0){
            int div=num/10;
            int rem=num%10;
            reverse=(reverse*10)+rem;
            num=div;
            
        }
        if(temp==reverse){
            System.out.println("palindrome");
        }
        else{
            System.out.println("Not Palindrome");
        }
    }
    
}