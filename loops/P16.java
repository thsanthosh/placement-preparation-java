/*
==========================================
Question 16

Print All Factors of a Number

Problem:
Given an integer N, print all the factors of the given number.

Sample Input:
12

Sample Output:
1 2 3 4 6 12
==========================================
*/
import java.util.*;
public class P16 {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int num=scan.nextInt();
        scan.close();
        for(int i=1;i<=num;i++){
            if(num%i==0){
                System.out.print(i+" ");
            }
        }
    }   
}
