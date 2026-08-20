
/*
11. Floyd's Triangle

Problem:
Given an integer N, print the following Floyd's triangle pattern.

Sample Input:
5

Sample Output:
1
2 3
4 5 6
7 8 9 10
11 12 13 14 15
*/
import java.util.Scanner;

public class P11 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        scan.close();
        int count = 0;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                count += 1;
                System.out.print(count + " ");
            }
            System.out.println();
        }
    }

}
