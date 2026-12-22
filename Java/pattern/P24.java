/*
==========================================
Question 24 – Inverted Alphabet Triangle

Sample Input:
5

Sample Output:
A B C D E
A B C D
A B C
A B
A
==========================================
*/

import java.util.Scanner;

class P24 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        for (int i = 1; i <= n; i++) {
            int num = 65;
            for (int j = n; j >= i; j--) {
                System.out.print((char) num + " ");
                num++;
            }
            System.out.println();
        }

        scan.close();
    }
}
