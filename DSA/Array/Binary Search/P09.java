/*
========================================
Problem 9 / 15 – Find Peak Element
Platform: LeetCode
Difficulty: Medium
Pattern: Binary Search on Slope
========================================

Problem Statement:

Unakku oru integer array nums[] kudukkappadum.

Oru Peak Element na, adhu pakkathula irukkura
elements-ai vida perusa irukkanum.

Peak Element-oda index return pannanum.

Important:
- Peak element multiple-ah irukkalam.
- Any one peak element index return pannalam.
- Binary Search use panni solve pannanum.

Example 1:

Input:
nums = [1, 2, 3, 1]

Output:
2

Explanation:
nums[2] = 3.

3 > 2 and 3 > 1.
So index 2 is a peak element.

Example 2:

Input:
nums = [1, 2, 1, 3, 5, 6, 4]

Output:
5

Explanation:
nums[5] = 6.

6 > 5 and 6 > 4.
So index 5 is a peak element.

Constraints:
- 1 <= nums.length <= 1000
- -2^31 <= nums[i] <= 2^31 - 1
- nums[i] != nums[i + 1] for all valid i.

Java Method:

public int findPeakElement(int[] nums)

========================================
*/

import java.util.*;
public class P09{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=scan.nextInt();
        }

        int low=0,high=n-1;
        while(low<high){
            int mid=low+(high-low)/2;

            if(arr[mid] < arr[mid+1]){
                low=mid+1;
            }
            else{
                high=mid;
            }
        }
        System.out.print(arr[low]);
        scan.close();

    }
}