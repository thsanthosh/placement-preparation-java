/*
==========================================
Question 14

Armstrong Number

Problem:
Given an integer N, check whether it is an Armstrong number or not.

Sample Input:
153

Sample Output:
Yes
==========================================
*/
import java.util.*;
public class P14 {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int num=scan.nextInt();
        scan.close();
        int num1=num;
        int temp=num;
        int result=0;
        int count=0;
        while(num1>0){
            int div1=num1/10;
            count++;
            num1=div1;
        }
        while(num>0){
            int div=num/10;
            int rem=num%10;
           result += (int)Math.pow(rem, count);
            num=div;
        }
        if(temp==result){
            System.out.println("Armstrong Number");
        }
        else{
                        System.out.println("Not Armstrong Number");

        }
    }
    
}
