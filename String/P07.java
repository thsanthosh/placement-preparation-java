
/*
7. Count Words

Problem Statement:
Given a string S, count the number of words in the string.
(Words are separated by spaces)

Sample Input:
S = "hello world java"

Sample Output:
3
*/
import java.util.Scanner;

public class P07 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("S = ");
        String str = scan.nextLine();
        scan.close();
        // logic
        String[] arr = str.split("\\s+");
        System.out.println(arr.length);
    }

}
