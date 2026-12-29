
/*
========================================
Problem 4 / 15 – First Bad Version
Platform: LeetCode
Difficulty: Easy
Pattern: Binary Search on Answer
========================================

Problem Statement:

Unakku n versions irukkum.

Versions:
1, 2, 3, 4, 5, ... n

Oru version bad version-ah irundha,
adhukku appuram varra ella versions-um
bad versions-ah irukkum.

Unakku isBadVersion(version) API already
available-ah irukkum.

API:
- isBadVersion(version) returns true
  if the version is bad.
- isBadVersion(version) returns false
  if the version is good.

Un task:

First bad version-ah binary search use panni
find pannanum.

Java Method:

public int firstBadVersion(int n)

Example 1:

Input:
n = 5
Bad version = 4

Output:
4

Explanation:

Version 1 -> Good
Version 2 -> Good
Version 3 -> Good
Version 4 -> Bad
Version 5 -> Bad

First bad version = 4.

Example 2:

Input:
n = 1
Bad version = 1

Output:
1

Constraints:
- 1 <= n <= 2^31 - 1
- There is at least one bad version.
- isBadVersion(version) API is available.

Important:
- Binary Search must be used.
- LeetCode provides isBadVersion API.
- Implement only firstBadVersion(int n).

========================================
*/
import java.util.*;

public class P04 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int bad = scan.nextInt();

        int low = 1, high = n;
        while (low <= high) {
            int mid = (high + low) / 2;
            if (mid >= bad) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        System.out.print(low);
        scan.close();
    }
}
