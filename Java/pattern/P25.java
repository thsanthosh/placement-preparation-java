/*
==========================================
Question 25 – Alphabet Pyramid

Sample Input:
5

Sample Output:
        A
      A B A
    A B C B A
  A B C D C B A
A B C D E D C B A
==========================================
*/

import java.util.Scanner;

class P25 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int count = 0;
        int gap = n - 1;
        for (int i = 1; i <= n; i++) {
            for (int k = 1; k <= gap; k++) {
                System.out.print("  ");
            }
            gap--;
            int num = 64;
            for (int j = 1; j <= i + count; j++) {
                if (j <= (((i + count) / 2) + 1)) {
                    num++;
                } else {
                    num--;
                }
                System.out.print((char) num + " ");

            }
            count += 1;
            System.out.println();
        }

        scan.close();
    }
}