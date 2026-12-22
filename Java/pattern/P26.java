/*
==========================================
Question 26 – 1 0 Triangle

Sample Input:
5

Sample Output:
1
1 0
1 0 1
1 0 1 0
1 0 1 0 1
==========================================
*/

import java.util.Scanner;

class P26 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                if (j % 2 == 0) {
                    System.out.print(0 + " ");
                } else {
                    System.out.print(1 + " ");
                }
            }
            System.out.println();
        }
        scan.close();
    }
}