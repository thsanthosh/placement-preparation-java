/*
5. Reverse the Array

Problem Statement:
Given an array of integers,
reverse the array.

Sample Input:
N = 5
Array = [1, 2, 3, 4, 5]

Sample Output:
[5, 4, 3, 2, 1]
*/
import java.util.Arrays;
import java.util.Scanner;

public class P05 {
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
        int first=0;
        int last=n-1;
        while(first<last){
            int temp=arr[first];
            arr[first]=arr[last];
            arr[last]=temp;
            first++;
            last--;
        }
        System.out.println(Arrays.toString(arr));
    }
}
