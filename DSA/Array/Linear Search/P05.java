
/*
==================================================
Problem 5 – Find Minimum and Maximum in an Array
Problem Number: 5
Platform   : Mentor Created
Difficulty : Easy
Pattern    : Find Minimum and Maximum Element

Problem Statement:

Given an integer array arr[], find both the
minimum and maximum elements present in the array.

Print the minimum element first, followed by
the maximum element.

Example 1:
Input:
arr[] = [1, 8, 7, 56, 90]

Output:
1 90

Explanation:
Minimum element = 1
Maximum element = 90

Example 2:
Input:
arr[] = [10, 5, 20, 3, 15]

Output:
3 20

Example 3:
Input:
arr[] = [7, 7, 7, 7]

Output:
7 7

Constraints:
1 <= arr.length <= 10^6
0 <= arr[i] <= 10^6

Pattern:
Linear Search – Complete Array Traversal

==================================================
*/
import java.util.Scanner;

class P05 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = scan.nextInt();
        }
        int min = arr[0];
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (max < arr[i]) {
                max = arr[i];
            }
            if (min > arr[i]) {
                min = arr[i];
            }
        }
        System.out.print(min+" ");
        System.out.println(max);
        scan.close();
    }
}