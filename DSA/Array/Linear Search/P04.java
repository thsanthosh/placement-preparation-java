/*
==================================================
Problem 4 – Count Items Matching a Rule
Platform   : LeetCode
Difficulty : Easy
Pattern    : Sequential Search
==================================================

Problem Statement:

You are given an array of items.

Each item contains three strings:
[type, color, name]

You are also given two strings:
ruleKey and ruleValue.

An item matches the rule if:

1. ruleKey == "type" and type == ruleValue
2. ruleKey == "color" and color == ruleValue
3. ruleKey == "name" and name == ruleValue

Return the total number of items that match
the given rule.

Examples:

Example 1:
Input:
items = [
  ["phone","blue","pixel"],
  ["computer","silver","lenovo"],
  ["phone","gold","iphone"]
]
ruleKey = "color"
ruleValue = "silver"

Output:
1

Explanation:
Only one item has color "silver".

Example 2:
Input:
items = [
  ["phone","blue","pixel"],
  ["computer","silver","phone"],
  ["phone","gold","iphone"]
]
ruleKey = "type"
ruleValue = "phone"

Output:
2

Explanation:
Two items have type "phone".

Constraints:
1 <= items.length <= 10^4

1 <= type.length, color.length, name.length <= 10
1 <= ruleValue.length <= 10

ruleKey is either:
"type", "color", or "name".

All strings contain lowercase English letters.

Original Problem Link:
https://leetcode.com/problems/count-items-matching-a-rule/

==================================================
*/

import java.util.Scanner;

public class P04 {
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
