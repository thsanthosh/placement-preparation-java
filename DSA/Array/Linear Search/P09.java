/*
========================================
Problem 9 – Counting Elements in Two Arrays
Platform: GeeksforGeeks (GFG)
Difficulty: Medium
Pattern: Nested Linear Search
========================================

Problem Statement:

Unakku rendu arrays kudukkappadum: a[] and b[].

a[] array-la irukkura ovvoru element-kum,
b[] array-la andha element-ai vida less than
or equal (<=) ah irukkura elements ethana
irukku nu count pannanum.

Example 1:

Input:
a[] = [4, 8, 7, 5, 1]
b[] = [4, 48, 3, 0, 1, 1, 5]

Output:
5 6 6 5 3

Explanation:
For 4 -> 5 elements
For 8 -> 6 elements
For 7 -> 6 elements
For 5 -> 5 elements
For 1 -> 3 elements

Expected Output:
5 6 6 5 3

========================================
*/

import java.util.Scanner;

class P09 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int m = scan.nextInt();
        int[] a = new int[n];
        int[] b = new int[m];
        for (int i = 0; i < a.length; i++) {
            a[i] = scan.nextInt();
        }
        for (int i = 0; i < b.length; i++) {
            b[i] = scan.nextInt();
        }
        for (int i = 0; i < a.length; i++) {
            int temp = a[i];
            int count = 0;
            for (int j = 0; j < b.length; j++) {
                if (temp >= b[j]) {
                    count++;
                }
            }
            System.out.print(count + " ");
        }
        System.out.println();
        scan.close();
    }
}