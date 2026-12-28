
/*
==================================================
Problem 7 – Find a Pair with a Given Sum
Problem Number: 7
Platform   : Mentor Created
Difficulty : Medium
Technique  : Linear Search
Pattern    : Nested Linear Search

Problem Statement:

Given an integer array arr[] and a target value
target, find whether there are two elements whose
sum equals the target.

If such a pair exists, print "Yes".
Otherwise, print "No".

Example 1:
Input:
n = 5
arr = [2, 7, 11, 15, 3]
target = 9

Output:
Yes

Explanation:
2 + 7 = 9.

Example 2:
Input:
n = 4
arr = [1, 2, 3, 4]
target = 10

Output:
No

Explanation:
No two elements have a sum equal to 10.

Example 3:
Input:
n = 4
arr = [3, 3, 5, 8]
target = 6

Output:
Yes

Explanation:
3 + 3 = 6.

Constraints:
2 <= arr.length <= 10^4
-10^5 <= arr[i] <= 10^5
-10^5 <= target <= 10^5

==================================================
*/
import java.util.Scanner;

class P07 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = scan.nextInt();
        }
        int target=scan.nextInt();
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(arr[i]+arr[j]==target){
                    System.out.print("Yes");
                    scan.close();
                    return;
                }
            }
        }
        System.out.print("No");
        scan.close();

    }
}