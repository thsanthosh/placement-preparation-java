/*
==========================================
Question 39 – Triangle of Numbers

Sample Input:
5

Sample Output:
1
21
321
4321
54321
==========================================
*/

import java.util.Scanner;

class P39 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int n = scan.nextInt();
        for (int i = 1; i <= n; i++) {
            int num = i;
            for (int j = 1; j <= i; j++) {
                System.out.print(num);
                num--;
            }
            System.out.println();
        }

        scan.close();
    }
}
