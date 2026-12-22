
/*
==========================================
Question 19 – Right Triangle (Numbers)

Sample Input:
5

Sample Output:
        1
      2 2
    3 3 3
  4 4 4 4
5 5 5 5 5
==========================================
*/
import java.util.Scanner;

class P19 {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);
    int n = scan.nextInt();
    int gab = n - 1;
    scan.close();
    for (int i = 1; i <= n; i++) {
      for (int j = 1; j <= gab; j++) {
        System.out.print("  ");
      }
      gab--;
      for (int k = 1; k <= i; k++) {
        System.out.print(i + " ");
      }
      System.out.println();
    }

  }
}
