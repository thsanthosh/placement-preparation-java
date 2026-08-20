
/*
3. Left Triangle

Problem:
Given an integer N, print the following left triangle pattern.

Sample Input:
5

Sample Output:
        *
      * *
    * * *
  * * * *
* * * * *
*/
import java.util.Scanner;

public class P03 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= i; k++) {
                System.out.print("* ");

            }
            System.out.println();
        }
        scan.close();

    }
}
