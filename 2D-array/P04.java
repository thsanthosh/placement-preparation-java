
/*
========================================
Program 4 – Column-wise Sum

Problem Statement:
Find and print the sum of each column.

Sample Input:
R = 3, C = 3
1 2 3
4 5 6
7 8 9

Sample Output:
12 15 18
========================================
*/

import java.util.Scanner;

public class P04 {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the Length of row");
        int n = scan.nextInt();
        System.out.println("Enter the length of coloums");
        int m = scan.nextInt();
        int[][] arr = new int[n][m];
        for (int i = 0; i <n ; i++) {
            for (int j = 0; j < m; j++) {
                arr[i][j] = scan.nextInt();
            }
        }
        for (int i = 0; i < m; i++) {
            int sum = 0;
            for (int j = 0; j < n; j++) {
                sum += arr[j][i];
            }
            System.out.println(sum+" ");
        }
        scan.close();

    }
}
