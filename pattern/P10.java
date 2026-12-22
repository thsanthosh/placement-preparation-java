/*
==========================================
Question 10 – Number Triangle (Inverted)

Sample Input:
5

Sample Output:
1 2 3 4 5
1 2 3 4
1 2 3
1 2
1
==========================================
*/

import java.util.Scanner;

class P10 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
        scan.close();
    }
}
