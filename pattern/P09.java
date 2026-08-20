
/*
9. Number Triangle

Problem:
Given an integer N, print the following number triangle pattern.

Sample Input:
5

Sample Output:
1
1 2
1 2 3
1 2 3 4
1 2 3 4 5
*/
import java.util.Scanner;

public class P09 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        scan.close();
        for (int i = 1; i <= n; i++) {
            int count = 0;
            for (int j = 1; j <= i; j++) {
                count += 1;
                System.out.print(count + " ");
            }
            System.out.println();
        }
    }
}
