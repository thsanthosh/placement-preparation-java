/*
6. Inverted Pyramid

Problem:
Given an integer N, print the following inverted pyramid pattern.

Sample Input:
5

Sample Output:
* * * * * * * * *
  * * * * * * *
    * * * * *
      * * *
        *
*/
import java.util.Scanner;

public class P06 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int count = n+(n-1);
        int space;
        for (int i = n; i >= 1; i--) {
            space = n - i;
            for (int k = 1; k <= space; k++) {
                System.out.print(" ");
            }
            if (i < n) {
                count -= 2;
            }
            for (int j = 1; j <= count; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        scan.close();
    }
}
