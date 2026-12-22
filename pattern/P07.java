/*
==========================================
Question 7 – Diamond

Sample Input:
5

Sample Output:
    *
  * * *
* * * * *
  * * *
    *
==========================================
*/

import java.util.Scanner;

class P07 {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);
    int n = scan.nextInt();
    int gap = n - ((n / 2) + 1);
    int s_range = 1;
    for (int i = 1; i <= n; i++) {
      for (int j = 1; j <= gap; j++) {
        System.out.print(" ");
      }
      if (i < ((n / 2) + 1)) {
        gap--;
      } else {
        gap++;
      }
      for (int k = 1; k <= s_range; k++) {
        System.out.print("*");
      }
      if (i < ((n / 2) + 1)) {
        s_range += 2;
      } else {
        s_range -= 2;
      }
      System.out.println();
    }
    scan.close();
  }
}