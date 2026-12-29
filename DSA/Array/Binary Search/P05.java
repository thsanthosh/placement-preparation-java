/*
========================================
Problem 5 / 15 – Guess Number Higher or Lower
Platform: LeetCode
Difficulty: Easy
Pattern: Binary Search
========================================

Problem Statement:

Oru secret number 1 to n range-kulla
select pannirukkaanga.

Andha secret number-ah nee guess pannanum.

Unakku guess(int num) nu oru API available-ah irukkum.

API 3 possible values return pannum:

- -1 -> Nee guess panna number secret number-ah
        vida perusu.

-  1 -> Nee guess panna number secret number-ah
        vida chinnadhu.

-  0 -> Nee correct-ah guess pannitta.

Un Task:

Binary Search use panni secret number-ah
find pannanum.

Java Method:

public int guessNumber(int n)

Example 1:

Input:
n = 10
Pick = 6

Output:
6

Explanation:
Secret number 6.
Correct-ah guess panna answer 6.

Example 2:

Input:
n = 1
Pick = 1

Output:
1

Constraints:
- 1 <= n <= 2^31 - 1
- 1 <= pick <= n

Important:
- Binary Search use pannanum.
- LeetCode already guess(int num) API provide pannum.
- Implement only guessNumber(int n).

========================================
*/

import java.util.Scanner;

class P05 {

    static int pick;

    public static int guess(int num) {
        if (num > pick) {
            return -1;
        } 
        else if (num < pick) {
            return 1;
        } 
        else {
            return 0;
        }
    }

    public static int guessNumber(int n) {
        int l = 1;
        int h = n;

        while (l <= h) {
            int mid = l + (h - l) / 2;

            int res = guess(mid);

            if (res == 0) {
                return mid;
            } 
            else if (res == 1) {
                l = mid + 1;
            } 
            else {
                h = mid - 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int n = scan.nextInt();
        pick = scan.nextInt();

        System.out.println(guessNumber(n));

        scan.close();
    }
}