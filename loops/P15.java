
/*
==========================================
Question 15

Prime Number

Problem:
Given an integer N, check whether the given number is Prime or Not Prime.

Sample Input:
7

Sample Output:
Prime
==========================================

*/
import java.util.*;
public class P15 {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int num=scan.nextInt();
        scan.close();
        int count=0;
        for(int i=1;i<=num;i++){
            if(num%i==0){
                count++;
            }
        }
        if(count==2){
            System.out.println("prime");
        }
        else{
             System.out.println("Not prime");
        }
    }   
}
