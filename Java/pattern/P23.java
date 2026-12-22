/*
==========================================
Question 23 – Alphabet Triangle

Sample Input:
5

Sample Output:
A
A B
A B C
A B C D
A B C D E
==========================================
*/

import java.util.Scanner;

class P23 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        for (int i = 1; i <= n; i++) {
            int num = 65;
            for (int j = 1; j <= i; j++) {
                System.out.print((char) num + " ");
                num++;
            }
            System.out.println();
        }

        scan.close();
    }
}
