/*
==========================================
Question 21 – Increasing Triangle

Sample Input:
5

Sample Output:
1
2 3
4 5 6
7 8 9 10
11 12 13 14 15
==========================================
*/

import java.util.Scanner;

class P21 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int num = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(num + " ");
                num++;
            }
            System.out.println();
        }
        scan.close();
    }
}