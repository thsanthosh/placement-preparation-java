/*
========================================
Program 18 – Sum of Each Row and Column

Problem Statement:
Find the sum of each row and each column
in the given matrix.

Sample Input:
R = 3, C = 3

1 2 3
4 5 6
7 8 9

Sample Output:
Row Sums:
6
15
24

Column Sums:
12
15
18

========================================
*/

import java.util.Scanner;

public class P18 {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.println("Enter rows:");
        int n = scan.nextInt();

        System.out.println("Enter columns:");
        int m = scan.nextInt();

        if (n <= 0 || m <= 0) {
            System.out.println("Invalid rows and columns");
            scan.close();
            return;
        }

        int[][] arr = new int[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                arr[i][j] = scan.nextInt();
            }
        }

        System.out.println("Row Sums:");

        for (int i = 0; i < n; i++) {
            int sum = 0;

            for (int j = 0; j < m; j++) {
                sum += arr[i][j];
            }

            System.out.println(sum);
        }

        System.out.println("Column Sums:");

        for (int i = 0; i < m; i++) {
            int sum = 0;

            for (int j = 0; j < n; j++) {
                sum += arr[j][i];
            }

            System.out.println(sum);
        }

        scan.close();
    }
}