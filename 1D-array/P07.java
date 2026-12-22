/*
Write a Java program to count the number of even and odd elements in a given integer array.

Input: N = 6, Array = [1, 2, 3, 4, 5, 6]

Expected Output: Even: 3 Odd: 3
*/
import java.util.Scanner;

public class P07 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter the length of array :");
        int n = scan.nextInt();
        if (n <= 0) {
            System.out.println("Enter the vaild array length ");
            scan.close();
            return;
        }
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter the array value :");
            arr[i] = scan.nextInt();
        }
        scan.close();
        // logic
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] % 2 == 0) {
                count++;
            }
        }
        System.out.println("The count of even number in the array is " + count);
        System.out.println("The count of odd number in the array is " + (n - count));
    }

}
