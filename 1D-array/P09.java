/*
9. Count Frequency of an Element

Write a Java program to count the number of times
a key element occurs in a given integer array.

Sample Input:

N = 7
Array = [1, 2, 3, 2, 4, 2, 5]
Key = 2

Expected Output:

3
*/

import java.util.Scanner;

public class P09 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter the length of array :");
        int n = scan.nextInt();
        if (n <= 0) {
            System.out.println("Enter the vaild array length ");
            scan.close();
            return;
        }
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter the array value :");
            arr[i] = scan.nextInt();
        }
        // logic
        System.out.println("Enter the Frequency Element in the array");
        int key = scan.nextInt();
        scan.close();
        boolean flag = false;
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] == key) {
                count++;
                flag = true;
            }
        }
        if (flag == false) {
            System.out.println("not available");
        } else {
            System.out.println("The frequency of the number is " + count);
        }
    }

}
