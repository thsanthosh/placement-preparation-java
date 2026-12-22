
/*
==================================================
Problem 1 – Array Search
Platform: GeeksforGeeks
Difficulty: Easy (Basic)
Pattern: Sequential Search

Problem Statement:
Given an integer array arr[] and an integer x,
find the first occurrence of x in the array.

If x is present, return its index.
Otherwise, return -1.

Examples:

Example 1:
Input:
arr = [1, 2, 3, 4]
x = 3

Output:
2

Example 2:
Input:
arr = [10, 8, 30, 4, 5]
x = 5

Output:
4

Example 3:
Input:
arr = [10, 8, 30]
x = 6

Output:
-1

Constraints:
1 <= arr.size <= 10^6
0 <= arr[i] <= 10^6
0 <= x <= 10^5

Problem Link:
https://www.geeksforgeeks.org/problems/search-an-element-in-an-array-1587115621/1

==================================================
*/
import java.util.Scanner;

public class P01 {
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