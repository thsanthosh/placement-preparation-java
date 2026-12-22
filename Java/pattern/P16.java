/*
==========================================
Question 16 – Half Pyramid (Numbers)

Sample Input:
5

Sample Output:
1
1 1
1 1 1
1 1 1 1
1 1 1 1 1
==========================================
*/

import java.util.Scanner;

class P16 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("1 ");
            }
            System.out.println();
        }
        scan.close();
    }
}