
/*
==========================================
Question 11 – Sum of Digits

Problem:
Given an integer N, find the sum of its digits.

Sample Input:
12345

Sample Output:
15
==========================================
*/

import java.util.Scanner;

class P11 {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int temp=scan.nextInt();
        temp=Math.abs(temp);
        scan.close();
        int sum=0;
        while(temp!=0){
            int num=temp%10;
            sum=sum+num;
            temp=temp/10;
        }
        System.out.println(sum);

    }
}
