/*
4. Average of Elements

Problem Statement:
Given an array of integers,
find the average of all elements in the array.

Sample Input:
N = 4
Array = [2, 4, 6, 8]

Sample Output:
5.0
*/
import java.util.Scanner;

public class P04 {
      public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter the length of array :");
        int n = scan.nextInt();
        if (n <= 0) {
            System.out.println("Enter the valid array length ");
            scan.close();
            return;
        }
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter the array value :");
            arr[i] = scan.nextInt();
        }
        scan.close();
        //logic
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += arr[i];
        }
        double result=(double)sum/(double)n;
        System.out.println("The Average of all element in the array is "+result);
    }
}
