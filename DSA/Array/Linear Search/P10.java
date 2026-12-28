//Find All Occurrences of a Target
// - Difficulty: Hard
// - Platform: Mentor Created
// - Pattern: Complete Linear Traversal
// Problem Statement
// Unakku oru integer array arr[] and target kudukkappadum.

// Array-la target value ethana places-la irukku nu find pannanum.

// Target irukkura ella indexes-um print pannanum.
// Example 1
// Input:
// n = 7
// arr = [5, 2, 5, 3, 5, 4, 5]
// target = 5

// Output:
// 0 2 4 6

// Example 2
// Input:
// n = 5
// arr = [1, 2, 3, 4, 5]
// target = 8

// Output:
// -1

import java.util.Scanner;

class P10 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int arr[] = new int[n];
        boolean flag = false;
        for (int i = 0; i < arr.length; i++) {
            arr[i] = scan.nextInt();
        }
        int target = scan.nextInt();
        for (int i = 0; i < arr.length; i++) {
            if (target == arr[i]) {
                System.out.print(i + " ");
                flag = true;
            }
        }
        if (flag == false) {
            System.out.println(-1);
        }
        scan.close();
    }
}