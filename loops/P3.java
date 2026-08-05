    /*
    ==========================================
    Question 3

    Print Even Numbers from 1 to N

    Problem:
    Given an integer N, print all even numbers from 1 to N.

    Sample Input:
    10

    Sample Output:
    2 4 6 8 10
    ==========================================
    */

    import java.util.Scanner;

    public class P3 {
        public static void main(String[] args) {
            Scanner scan = new Scanner(System.in);
            int a= scan.nextInt();
            for(int i=1;i<=a;i++){
                if(i%2==0){
                    System.out.println(i);
                }
            }


        }
    }
