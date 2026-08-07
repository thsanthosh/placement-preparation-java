/*
==========================================
Question 13

Product of Digits

Problem:
Given an integer N, print the product of all digits in the given number.

Sample Input:
1234

Sample Output:
24
==========================================
*/
import java.util.*;
public class P13 {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int num=scan.nextInt();
        scan.close();
        int product=1;
        while(num>0){
            int div=num/10;
            int rem=num%10;
            product*=rem;
            num=div;


        }
        System.out.println(product);
    }
    
}
