
/*
========================================
Program 5 – Find Maximum Element

Problem Statement:
Find the maximum element in the matrix.

Sample Input:
R = 3, C = 3
1 8 3
4 5 6
7 2 9

Sample Output:
9
========================================
*/

import java.util.*;

public class P05 {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.println("Enter the Length of row");
        int n = scan.nextInt();
        System.out.println("Enter the length of coloums");
        int m = scan.nextInt();
        int[][] arr = new int[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                arr[i][j] = scan.nextInt();
            }
        }
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (max < arr[i][j]) {
                    max = arr[i][j];
                }
            }
        }
        System.out.println(max);
        scan.close();

    }
}
