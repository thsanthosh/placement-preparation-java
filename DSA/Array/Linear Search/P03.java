/*
==================================================
Problem 3 – Find Numbers with Even Number of Digits
Platform   : LeetCode
Difficulty : Easy
Pattern    : Array Traversal
==================================================

Problem Statement:

Given an array nums of integers, return how many
of them contain an even number of digits.

Examples:

Example 1:
Input:
nums = [12, 345, 2, 6, 7896]

Output:
2

Explanation:
12 contains 2 digits (even).
345 contains 3 digits (odd).
2 contains 1 digit (odd).
6 contains 1 digit (odd).
7896 contains 4 digits (even).

Therefore, only 12 and 7896 contain an even
number of digits.

Example 2:
Input:
nums = [555, 901, 482, 1771]

Output:
1

Explanation:
Only 1771 contains an even number of digits.

Constraints:
1 <= nums.length <= 500
1 <= nums[i] <= 10^5

Original Problem Link:
https://leetcode.com/problems/find-numbers-with-even-number-of-digits/

==================================================
*/

import java.util.Scanner;

public class P03 {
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
        int count = 0;
        for (int i = 0; i < n; i++) {
            int digit = 0;
            while (arr[i] > 0) {
                arr[i] = arr[i] / 10;
                digit++;
            }
            if (digit % 2 == 0) {
                count++;
            }
        }
        System.out.println(count);
        scan.close();
    }
}
