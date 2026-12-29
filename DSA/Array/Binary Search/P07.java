/*
========================================
Problem 7 / 15 – Find First and Last Position
Platform: LeetCode
Difficulty: Medium
Pattern: First & Last Occurrence
========================================

Problem Statement:

Unakku ascending order-la sorted aana integer
array nums[] and oru integer target kudukkappadum.

Target array-la irundha:
1. First occurrence index find pannanum.
2. Last occurrence index find pannanum.

Target array-la illana:
[-1, -1] return pannanum.

Example 1:

Input:
nums = [5, 7, 7, 8, 8, 10]
target = 8

Output:
[3, 4]

Explanation:
First occurrence of 8 = Index 3
Last occurrence of 8 = Index 4

Example 2:

Input:
nums = [5, 7, 7, 8, 8, 10]
target = 6

Output:
[-1, -1]

Explanation:
6 array-la illai.

Example 3:

Input:
nums = []
target = 0

Output:
[-1, -1]

Constraints:
- 0 <= nums.length <= 10^5
- -10^9 <= nums[i] <= 10^9
- nums is sorted in non-decreasing order.
- -10^9 <= target <= 10^9

Important:
- Time Complexity should be O(log n).
- Binary Search use panni solve pannanum.

========================================
*/

import java.util.*;

public class P07 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int n = scan.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = scan.nextInt();
        }

        int target = scan.nextInt();

        int first = -1, last = -1;

        // Find First Occurrence
        int low = 0, high = n - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == target) {
                first = mid;
                high = mid - 1;
            }
            else if (arr[mid] < target) {
                low = mid + 1;
            }
            else {
                high = mid - 1;
            }
        }

        // Find Last Occurrence
        low = 0;
        high = n - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == target) {
                last = mid;
                low = mid + 1;
            }
            else if (arr[mid] < target) {
                low = mid + 1;
            }
            else {
                high = mid - 1;
            }
        }

        System.out.println("[" + first + "," + last + "]");
        scan.close();
    }
}