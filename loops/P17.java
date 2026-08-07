/*
==========================================
Question 17

Perfect Number

Problem:
Given an integer N, check whether the given number is a Perfect Number or not.

Sample Input:
6

Sample Output:
Perfect Number
==========================================
*/
import java.util.Scanner;
public class P17 {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int n= scan.nextInt();
        scan.close();
        int sum=0;
        for(int i=1;i<n;i++){
            if(n%i==0){
                sum=sum+i;
            }
        }
        if(sum==n){
            System.out.println("Perfect Number");
        }
        else{
            System.out.println("not a perfect number");
        }
    }

    
}