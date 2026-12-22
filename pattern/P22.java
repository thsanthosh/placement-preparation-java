/*
==========================================
Question 22 – Decreasing Triangle

Sample Input:
5

Sample Output:
15
14 13
12 11 10
9 8 7 6
5 4 3 2 1
==========================================
*/

import java.util.Scanner;

class P22 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int num = (n * (n + 1)) / 2;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(num + " ");
                num--;
            }
            System.out.println();
        }
        scan.close();
    }
}
