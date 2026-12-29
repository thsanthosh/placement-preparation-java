/*
========================================
Problem 8 / 15 – Search a 2D Matrix
Platform: LeetCode
Difficulty: Medium
Pattern: Binary Search in 2D Array
========================================

Problem Statement:

Unakku oru m x n matrix kudukkappadum.

Matrix-la rendu conditions irukkum:

1. Ovvoru row-um ascending order-la sorted-ah irukkum.

2. Oru row-oda last element,
   next row-oda first element-ah vida chinnadha irukkum.

Un task:

Target value matrix-la irukka illaya nu
find pannanum.

Target irundha true return pannanum.
Target illana false return pannanum.

Example 1:

Input:
matrix = [
    [1,  3,  5,  7],
    [10, 11, 16, 20],
    [23, 30, 34, 60]
]

target = 3

Output:
true

Explanation:
3 matrix-la first row, index 1-la irukku.

Example 2:

Input:
matrix = [
    [1,  3,  5,  7],
    [10, 11, 16, 20],
    [23, 30, 34, 60]
]

target = 13

Output:
false

Explanation:
13 matrix-la illai.

Example 3:

Input:
matrix = [[1]]

target = 1

Output:
true

Constraints:
- 1 <= m, n <= 100
- -10^4 <= matrix[i][j] <= 10^4
- Rows are sorted in ascending order.
- Each row's first element is greater than
  the previous row's last element.

Important:
- Binary Search use panni solve pannanum.
- Time Complexity: O(log(m * n)).

========================================
*/

import java.util.*;
public class P08{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        int r=scan.nextInt();
        int c=scan.nextInt();
        int[][] mat=new int[r][c];
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                mat[i][j]=scan.nextInt();
            }
        }
        int target=scan.nextInt();
        int low=0,high=(r*c)-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            int row=mid/c;
            int col=mid%c;
            if(mat[row][col]==target){
                System.out.print("True");
                scan.close();
                return;
            }
            else if(mat[row][col] < target){
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        System.out.print("False");
        scan.close();

    }
}