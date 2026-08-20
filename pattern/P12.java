
/*
12. 0-1 Triangle

Problem:
Given an integer N, print the following 0-1 triangle pattern.

Sample Input:
5

Sample Output:
1
0 1
1 0 1
0 1 0 1
1 0 1 0 1
*/
import java.util.Scanner;

public class P12 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        scan.close();
        for (int i = 1; i <= n; i++) {
            if (i % 2 != 0) {
                for (int j = 1; j <= i; j++) {
                    if (j % 2 != 0) {
                        System.out.print(" 1 ");
                    } else {
                        System.out.print(" 0 ");
                    }
                }
            } else {
                for (int j = 1; j <= i; j++) {
                    if (j % 2 != 0) {
                        System.out.print(" 0 ");
                    } else {
                        System.out.print(" 1 ");
                    }
                }

            }
            System.out.println();

        }
    }

}
