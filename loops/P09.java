
/*
==========================================
Question 9

Count Digits

Problem:
Given an integer N, count the number of digits in N.

Sample Input:
12345

Sample Output:
5
==========================================
*/
import java.util.*;

public class P09 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();
        scan.close();
        int count = 0;
        while (num > 0) {
            int div = num / 10;

            count++;
            num = div;

        }
        System.out.println(count);

    }

}
