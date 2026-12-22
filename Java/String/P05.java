
/*
5. Count Consonants

Problem Statement:
Given a string S, count the number of consonants in the string.

Sample Input:
S = "programming"

Sample Output:
7
*/
import java.util.Scanner;

public class P05 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("S = ");
        String str = scan.nextLine();
        scan.close();
        // logic
        char[] arr = str.toCharArray();
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (Character.isLetter(arr[i])) {
                if (arr[i] != 'a' && arr[i] != 'e' && arr[i] != 'i' && arr[i] != 'o' && arr[i] != 'u' && arr[i] != 'A'
                        && arr[i] != 'E' && arr[i] != 'I' && arr[i] != 'O' && arr[i] != 'U') {
                    count++;
                }
            }
        }
        System.out.println("the count of Consonants is " + count);
    }
}
