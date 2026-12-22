/*
========================================
Program 25 – Search an Element in a Matrix

Problem Statement:
Given a matrix and a target element,
search whether the target element is present
in the matrix.

If found, print its position (row and column).
Otherwise, print "Element Not Found".

Sample Input:
R = 3, C = 3

1 2 3
4 5 6
7 8 9

Target = 5

Sample Output:
Element Found
Row: 2
Column: 2
========================================
*/

import java.util.Scanner;

public class P25 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter rows: ");
        int n = scan.nextInt();

        System.out.print("Enter columns: ");
        int m = scan.nextInt();

        int[][] arr = new int[n][m];

        // Read matrix
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                arr[i][j] = scan.nextInt();
            }
        }

        System.out.print("Enter target element: ");
        int target = scan.nextInt();
        boolean flag = false;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (target == arr[i][j]) {
                    System.out.println("Element Found");
                    System.out.println("row: " + (i + 1));
                    System.out.println("Column: " + (j + 1));
                    flag = true;
                    break;
                }
            }
            if(flag==true){
                break;
            }
        }
        if (flag == false) {
           System.out.println("Element Not Found");
        }

        scan.close();
    }
}