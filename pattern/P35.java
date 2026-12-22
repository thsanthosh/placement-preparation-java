    /*
    ==========================================
    Question 35 – Sandglass Pattern

    Sample Input:
    5

    Sample Output:
    * * * * *
    * * * *
        * * *
        * *
            *
        * *
        * * *
    * * * *
    * * * * *
    ==========================================
    */

    import java.util.Scanner;

    class P35 {
        public static void main(String[] args) {
            Scanner scan = new Scanner(System.in);

            int n = scan.nextInt();
            int gab = 0;
            for (int i = 1; i <= n; i++) {
                for (int j = 1; j <= gab; j++) {
                    System.out.print(" ");
                }
                gab++;
                for (int k = gab; k <= n; k++) {
                    System.out.print("*");
                }
                System.out.println();
            }
            gab = n - 1;
            for (int i = 1; i <= n; i++) {
                for (int j = 1; j <= gab; j++) {
                    System.out.print(" ");
                }
                gab--;
                for (int k = 1; k <= i; k++) {
                    System.out.print("*");
                }
                System.out.println();
            }

            scan.close();
        }
    }
