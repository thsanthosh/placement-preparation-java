
/*
========================================
Program 6 – Find Minimum Element

Problem Statement:
Find the minimum element in the matrix.

Sample Input:
R = 3, C = 3
1 8 3
4 5 6
7 2 9

Sample Output:
1
========================================
*/
import java.util.Scanner;

public class P06 {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.println("Enter the Length of row");
        int n = scan.nextInt();
        System.out.println("Enter the length of coloums");
        int m = scan.nextInt();
        if (n <= 0 || m <= 0) {
            System.out.println("Enter the valid range of n and m");
            scan.close();
            return;
        }
        int[][] arr = new int[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                arr[i][j] = scan.nextInt();
            }
        }
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (min > arr[i][j]) {
                    min = arr[i][j];
                }
            }
        }
        System.out.println(min);
        scan.close();

    }
}
