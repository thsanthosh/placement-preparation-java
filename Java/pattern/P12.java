/*
==========================================
Question 12 – 0-1 Triangle

Sample Input:
5

Sample Output:
1
0 1
1 0 1
0 1 0 1
1 0 1 0 1
==========================================
*/

import java.util.Scanner;

class P12 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                if ((i % 2 == 0 && j % 2 == 0) || (i % 2 != 0 && j % 2 != 0)) {
                    System.out.print(1 + " ");
                } else {
                    System.out.print(0 + " ");
                }
            }
            System.out.println();
        }
        scan.close();
    }
}