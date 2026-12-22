import java.util.Scanner;

public class P12 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("S = ");
        String str = scan.nextLine();
        int[] arr = new int[26];
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            arr[c - 'a']++;
        }
        int maxCount = 0;
        char max = ' ';

        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            int val = c - 'a';

            if (arr[val] > maxCount) {
                maxCount = arr[val];
                max = c;
            }
        }

        System.out.println(max);

        scan.close();
    }
}