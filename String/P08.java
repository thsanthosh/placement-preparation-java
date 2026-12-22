/*
8. Remove Spaces

Problem Statement:
Given a string S, remove all the spaces
from the string.

Sample Input:
S = "h e l l o w o r l d"

Sample Output:
helloworld
*/

import java.util.Scanner;

public class P08 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("S = ");
        String str = scan.nextLine();
        scan.close();
        // logic
        char[] arr = str.toCharArray();
        int k = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != ' ') {
                arr[k] = arr[i];
                k++;
            }
        }
        for (int i = 0; i < k; i++) {
            System.out.print(arr[i]);
        }
    }

}
