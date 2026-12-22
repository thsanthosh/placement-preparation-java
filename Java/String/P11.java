import java.util.Scanner;

public class P11 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("S = ");
        String str = scan.nextLine();
        int[] arr = new int[26];
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            arr[c - 'a']++;
        }
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            int val = c - 'a';
            if (arr[val] > 0) {
                System.out.print(c);
                arr[val] = 0;
            }
        }
        System.out.println();

        scan.close();
    }
}