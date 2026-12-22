/*
==========================================
Question 29 – Rectangle

Sample Input:
5

Sample Output:
* * * * * *
* * * * * *
* * * * * *
* * * * * *
* * * * * *
==========================================
*/

import java.util.Scanner;

class P29 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n + 1; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        scan.close();
    }
}