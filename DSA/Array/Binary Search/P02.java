
/*
========================================
Problem 2 / 15 – Search Insert Position
Platform: LeetCode
Difficulty: Easy
Pattern: Lower Bound (Binary Search)
========================================

Problem Statement:

Unakku ascending order-la sorted aana integer
array nums[] and oru integer target kudukkappadum.

Rules:
1. Target already array-la irundha, adhan index return pannanum.
2. Target illana, sorted order maintain aagura
   maari insert panna vendiya index return pannanum.

Example 1:

Input:
nums = [1, 3, 5, 6]
target = 5

Output:
2

Explanation:
5 already array-la irukku.
Adhu index 2-la irukku.

Example 2:

Input:
nums = [1, 3, 5, 6]
target = 2

Output:
1

Explanation:
2 array-la illa.
Index 1-la insert panna sorted order maintain aagum.

Example 3:

Input:
nums = [1, 3, 5, 6]
target = 7

Output:
4

Explanation:
7 array-la illa.
Array-oda end-la insert pannanum.

Example 4:

Input:
nums = [1, 3, 5, 6]
target = 0

Output:
0

Explanation:
0 array-oda beginning-la insert pannanum.

Constraints:
- 1 <= nums.length <= 10^4
- -10^4 <= nums[i] <= 10^4
- nums contains distinct values.
- nums is sorted in ascending order.

========================================
*/
import java.util.Scanner;

class P02 {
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