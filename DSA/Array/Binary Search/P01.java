/*
========================================
Problem 1 / 15 – Binary Search
Platform: LeetCode
Difficulty: Easy
Pattern: Classic Binary Search
========================================

Problem Statement:

Unakku ascending order-la sorted aana integer
array nums[] and oru integer target kudukkappadum.

Nee target array-la irukka nu search pannanum.

Rules:
1. Target array-la irundha, adhu irukkura index return pannanum.
2. Target array-la illana -1 return pannanum.
3. Binary Search algorithm use panni solve pannanum.

Example 1:

Input:
nums = [-1, 0, 3, 5, 9, 12]
target = 9

Output:
4

Explanation:
Array-la 9 irukku.
Adhu index 4-la irukku.

Example 2:

Input:
nums = [-1, 0, 3, 5, 9, 12]
target = 2

Output:
-1

Explanation:
Array-la 2 illai.

Constraints:
- 1 <= nums.length <= 10^4
- -10^4 <= nums[i], target <= 10^4
- All integers in nums are unique.
- nums is sorted in ascending order.

========================================
*/

import java.util.Scanner;

class P01 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = scan.nextInt();
        }
        int target = scan.nextInt();
        int l = 0;
        int u = n - 1;
        boolean found = false;
        while (l <= u) {
            int mid = (l + u) / 2;
            if (arr[mid] == target) {
                System.out.println(mid);
                found = true;
                scan.close();
                return;
            } else if (arr[mid] < target) {
                l = mid + 1;
            } else if (arr[mid] > target) {
                u = mid - 1;
            }
        }
        if (found == false) {
            System.out.println(l);
        }
        scan.close();
    }
}