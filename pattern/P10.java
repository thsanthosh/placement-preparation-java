/*
10. Number Pyramid

Problem:
Given an integer N, print the following number pyramid pattern.

Sample Input:
5

Sample Output:
    1
   123
  12345
 1234567
123456789
*/
import java.util.Scanner;
public class P10 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int count = 1;
        int space;
        int num;
        for (int i = 1; i <= n; i++) {
            space = n - i;
            num=0;
            for (int k = 1; k <= space; k++) {
                System.out.print(" ");
            }
            if (i >= 2) {
                count += 2;
            }
            for (int j = 1; j <= count; j++) {
                num=num+1;
                System.out.print(num);
            }
            System.out.println();
        }
        scan.close();
    }   
}
