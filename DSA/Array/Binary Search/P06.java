/*
========================================
Problem 6 / 15 – Search in Rotated Sorted Array
Platform: LeetCode
Difficulty: Medium
Pattern: Modified Binary Search
========================================

Problem Statement:

Unakku ascending order-la sorted aana integer
array nums[] kudukkappadum.

Aana andha array oru particular position-la
rotate panniruppanga.

Example:

Original Sorted Array:
[0, 1, 2, 4, 5, 6, 7]

Rotated Array:
[4, 5, 6, 7, 0, 1, 2]

Unakku oru integer target kudukkappadum.

Rules:
1. Target array-la irundha, adhan index return pannanum.
2. Target array-la illana -1 return pannanum.
3. Modified Binary Search use panni solve pannanum.

Example 1:

Input:
nums = [4, 5, 6, 7, 0, 1, 2]
target = 0

Output:
4

Explanation:
0 array-la index 4-la irukku.

Example 2:

Input:
nums = [4, 5, 6, 7, 0, 1, 2]
target = 3

Output:
-1

Explanation:
3 array-la illai.

Example 3:

Input:
nums = [1]
target = 0

Output:
-1

Constraints:
- 1 <= nums.length <= 5000
- -10^4 <= nums[i] <= 10^4
- All values of nums are unique.
- nums is originally sorted in ascending order
  and then rotated at some pivot.
- -10^4 <= target <= 10^4

========================================
*/

import java.util.Scanner;

class P06 {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);
    int n = scan.nextInt();
    int[] arr = new int[n];
    for (int i = 0; i < n; i++) {
      arr[i] = scan.nextInt();
    }
    int target = scan.nextInt();
    int low = 0;
    int high = n - 1;
    while (low <= high) {
      int mid = low + (high - low) / 2;
      if (arr[mid] == target) {
        System.out.print(mid);
        scan.close();
        return;
      }
      if (arr[low] <= arr[mid]) {
        if (target >= arr[low] && target < arr[mid]) {
          high = mid - 1;
        } else {
          low = mid + 1;
        }
      } else {
        if (target > arr[mid] && target <= arr[high]) {
          low = mid + 1;
        } else {
          high = mid - 1;
        }
      }
    }
    System.out.print(-1);
    scan.close();
  }
}