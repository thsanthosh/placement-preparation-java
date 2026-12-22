/*
========================================
Program 16 – Check Symmetric Matrix

Problem Statement:
Given a square matrix, check whether the
matrix is symmetric or not.

Sample Input:
N = 3

1 2 3
2 4 5
3 5 6

Sample Output:
Symmetric Matrix

========================================
*/

import java.util.Scanner;

public class P16 {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.println("Enter rows:");
        int n = scan.nextInt();

        System.out.println("Enter columns:");
        int m = scan.nextInt();
        if(n!=m){
            System.out.println("we need equal row and coloum");
            scan.close();
            return ;
        }

        int[][] arr = new int[n][m];
        int[][] arr1 = new int[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                arr[i][j] = scan.nextInt();
            }
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                arr1[i][j] = arr[j][i];
            }
        }

        boolean flag = true;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (arr[i][j] != arr[j][i])
                    flag = false;
            }
            System.out.println();
        }
        if (flag == true) {
            System.out.println("yes");
        } else {
            System.out.println("no");
        }

        scan.close();
    }
}
