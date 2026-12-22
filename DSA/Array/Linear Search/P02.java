
/*
==================================================
Problem 2 – First and Last in Unsorted
Platform   : GeeksforGeeks
Difficulty : Easy
Pattern    : Sequential Search
==================================================

Problem Statement:

Given an array arr[] and an integer x, find the
first and last occurrences of x in the array.

Return the indices of the first and last occurrences.

If x is not present in the array, return -1.

Examples:

Example 1:
Input:
arr = [1, 2, 3, 2, 4, 2]
x = 2

Output:
1 5

Explanation:
The first occurrence of 2 is at index 1.
The last occurrence of 2 is at index 5.

Example 2:
Input:
arr = [5, 6, 7, 8]
x = 3

Output:
-1

Explanation:
Element 3 is not present in the array.

Example 3:
Input:
arr = [4, 4, 4, 4]
x = 4

Output:
0 3

Explanation:
The first occurrence is at index 0.
The last occurrence is at index 3.

Constraints:
1 <= arr.length <= 10^5
0 <= arr[i] <= 10^6
0 <= x <= 10^6

Original Problem Link:
https://www.geeksforgeeks.org/problems/find-index4752/1

==================================================
*/
import java.util.Scanner;

public class P02 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        if (n < 1) {
            System.out.println(-1);
            scan.close();
            return;
        }
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = scan.nextInt();
        }
        int t = scan.nextInt();
        boolean flag = false;
        for (int i = 0; i < n; i++) {
            if (arr[i] == t) {
                System.out.print(i+" ");
                flag = true;
                break;
            }
        }
        for (int i = n - 1; i >=0; i--) {
            if (arr[i] == t) {
                System.out.println(i);
                flag = true;
                break;
            }
        }
        if (!flag) {
            System.out.println(-1);
        }
        scan.close();
    }
}