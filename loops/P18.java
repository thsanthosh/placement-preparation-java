/*
==========================================
Question 18

Strong Number

Problem:
Given an integer N, check whether the given number is a Strong Number or not.

Sample Input:
145

Sample Output:
Strong Number
==========================================
*/
import  java.util.Scanner;
public class P18 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num=scan.nextInt();
        scan.close();
        int temp=num;
        int factorial=1;
        int sum=0;
        while(num>0){
            int div=num/10;
            int rem=num%10;
            for(int i=1;i<=rem;i++){
                factorial*=i;
            }
            sum+=factorial;
            factorial=1;
            num=div;
        }
        if(temp==sum){
            System.out.println("Strong Number");
        }else{
            System.out.println("Not a Strong Number");
        }
    } 
}
