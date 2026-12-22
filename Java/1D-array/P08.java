/*
8. Linear Search

Write a Java program to perform a linear search in a given integer array.
Search for a key element.

If the key is found, print its index.
Otherwise, print -1.

Sample Input:
N = 5
Array = [4, 7, 1, 9, 6]
Key = 9

Expected Output:
3
*/

import java.util.Scanner;

public class P08 {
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
        System.out.println("Enter the Search Element in the array");
        int key = scan.nextInt();
        scan.close();
        boolean flag = false;
        for (int i = 0; i < n; i++) {
            if (arr[i] == key) {
                System.out.print("the position of your key element is : " + i);
                flag = true;
                break;
            }
        }
        if (flag == false) {
            System.out.println("not available");
        }
    }

}
