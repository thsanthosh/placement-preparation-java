
/*
==========================================
Question 21

Prime Numbers in Range

Problem:
Given two integers L and R, print all prime numbers in the range L to R.

Sample Input:
10 20

Sample Output:
11 13 17 19
==========================================
*/
import java.util.Scanner;

public class P21 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int a = scan.nextInt();
        int b = scan.nextInt();
        scan.close();
        int count = 0;

        for (int i = a + 1; i < b; i++) {
            for (int j = 1; j <= i; j++) {
                if (i % j == 0) {
                    count++;
                }
            }
            if (count == 2) {
                System.out.print(i+ " ");
            }
            count=0;
        }

    }
}
