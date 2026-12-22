
/*
========================================
Program 2 – Sum of All Elements

Problem Statement:
Find the sum of all elements in the matrix.

Sample Input:
R = 3, C = 3
1 2 3
4 5 6
7 8 9

Sample Output:
45
========================================
*/

import java.util.Scanner;

public class P02 {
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
        int sum = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                sum += arr[i][j];
            }
        }
        System.out.println(sum);
        scan.close();

    }
}
