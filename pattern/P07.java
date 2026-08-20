
/*
7. Diamond

Problem:
Given an integer N, print the following diamond pattern.

Sample Input:
5

Sample Output:
        *
      * * *
    * * * * *
  * * * * * * *
* * * * * * * * *
  * * * * * * *
    * * * * *
      * * *
        *
*/
import java.util.*;

public class P07 {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);
    int n = scan.nextInt();
    int count = 1;
    int space = n;
    for (int i = 1; i <= n + (n - 1); i++) {
      if (i <=n) {
        space -= 1;
        if (i >= 2)  {
          count += 2;
        }
      } else {
        space = space + 1;
        count -= 2;
      }
      for (int k = 1; k <= space; k++) {
        System.out.print(" ");
      }
      for (int j = 1; j <= count; j++) {
        System.out.print("* ");
      }
      System.out.println();
    }
    scan.close();
  }

}
