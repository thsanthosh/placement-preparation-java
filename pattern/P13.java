/*
==========================================
Question 13 – Pascal Triangle

Sample Input:
5

Sample Output:
1
1 1
1 2 1
1 3 3 1
1 4 6 4 1
==========================================
*/

import java.util.Scanner;

class P13 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int n = scan.nextInt();

        for (int i = 1; i <= n; i++) {
            int num = 1;

            for (int j = 1; j <= i; j++) {
                System.out.print(num + " ");

                if (j < i) {
                    num = num * (i - j) / j;
                }
            }

            System.out.println();
        }

        scan.close();
    }
}