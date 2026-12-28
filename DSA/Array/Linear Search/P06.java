/*
==================================================
Problem 6 – Majority Element
Problem Number: 6
Platform   : LeetCode
Difficulty : Easy (LeetCode)
Pattern    : Frequency Counting / Array Traversal

Problem Statement:

Given an array nums of size n, return the majority
element.

The majority element is the element that appears
more than floor(n / 2) times.

You may assume that the majority element always
exists in the array.

Example 1:
Input:
nums = [3, 2, 3]

Output:
3

Example 2:
Input:
nums = [2, 2, 1, 1, 1, 2, 2]

Output:
2

Constraints:
1 <= nums.length <= 5 * 10^4
-10^9 <= nums[i] <= 10^9

Original Problem Link:
https://leetcode.com/problems/majority-element/

==================================================
*/

import java.util.Scanner;

class P06 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int[] arr = new int[n];
        boolean found = false;
        for (int i = 0; i < arr.length; i++) {
            arr[i] = scan.nextInt();
        }
        for (int i = 0; i < arr.length; i++) {
            int count = 0;
            for (int j = 0; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                }
            }
            if (count > n / 2) {
                System.out.println(arr[i]);
                found = true;
                break;
            }
            count = 0;
        }
        if (found == false) {
            System.out.println("-1");
        }
        scan.close();
    }
}
