
/*
==================================================
Problem 4 – Largest in Array
Problem Number: 4
Platform   : GeeksforGeeks
Difficulty : Easy (GFG: Basic)
Pattern    : Find Maximum Element

Problem Statement:
Given an integer array arr[], find and return
the largest element present in the array.

Example 1:
Input:
arr[] = [1, 8, 7, 56, 90]

Output:
90

Explanation:
The largest element in the array is 90.

Constraints:
1 <= arr.size() <= 10^6
0 <= arr[i] <= 10^6

Problem Link:
https://www.geeksforgeeks.org/problems/largest-element-in-array4009/1
==================================================
*/
import java.util.Scanner;

class P04 {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);
    int n = scan.nextInt();
    int[] arr = new int[n];
    int max = arr[0];
    for (int i = 0; i < arr.length; i++) {
      arr[i] = scan.nextInt();
    }
    for (int i = 1; i < arr.length; i++) {
      if (max < arr[i]) {
        max = arr[i];
      }
    }
    System.out.println(max);
    scan.close();
  }
}