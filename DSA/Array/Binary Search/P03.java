/*
========================================
Problem 3 / 15 – Sqrt(x)
Platform: LeetCode
Difficulty: Easy
Pattern: Binary Search on Answer
========================================

Problem Statement:

Unakku oru non-negative integer x kudukkappadum.

Nee x-oda square root calculate pannanum.

Conditions:
1. Decimal values return panna koodadhu.
2. Integer part mattum return pannanum.
3. Round off panna koodadhu.
4. Floor value return pannanum.

Example 1:

Input:
x = 4

Output:
2

Explanation:
2 * 2 = 4.
So answer 2.

Example 2:

Input:
x = 8

Output:
2

Explanation:
3 * 3 = 9. Idhu 8-ah vida perusu.
2 * 2 = 4. Idhu 8-ah vida small.

Square root of 8 = 2.828...
Decimal return panna koodadhu.
So answer 2.

Example 3:

Input:
x = 0

Output:
0

Example 4:

Input:
x = 15

Output:
3

Constraints:
- 0 <= x <= 2^31 - 1

========================================
*/

import java.util.Scanner;

class P03 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int x = scan.nextInt();

        int l = 0;
        int u = x;
        int ans = 0;

        while (l <= u) {
            int mid = l + (u - l) / 2;

            long sqr = (long) mid * mid;

            if (sqr == x) {
                ans = mid;
                break;
            } 
            else if (sqr < x) {
                ans = mid;
                l = mid + 1;
            } 
            else {
                u = mid - 1;
            }
        }

        System.out.println(ans);
        scan.close();
    }
}