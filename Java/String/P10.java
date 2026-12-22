
/*
10. First Non-Repeating Character

Problem Statement:
Given a string S, find the first non-repeating
character. If none, print '#'.

Sample Input:
S = "swiss"

Sample Output:
w
*/
import java.util.Scanner;

public class P10 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("S = ");
        String str = scan.nextLine();
        scan.close();

        int[] arr = new int[26];

        // Frequency counting
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            arr[c - 'a']++;
        }

        // Find first non-repeating character
        boolean flag = false;

        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            int val = c - 'a';

            if (arr[val] == 1) {
                System.out.println(c);
                flag = true;
                break;
            }
        }

        if (flag == false) {
            System.out.println("#");
        }
    }
}