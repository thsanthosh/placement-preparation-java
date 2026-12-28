// Problem 8 – Two Repeated Elements
// - Platform: GFG
// - Difficulty: Medium
// - Pattern: Repeated Linear Traversal
// Problem link: Two Repeated Elements – GFG
// Problem
// Unakku n + 2 size ulla array kudukkappadum. Array-la 1 to n varaikkum elements irukkum. Aana exactly two elements mattum repeated-ah irukkum.

// Andha rendu repeated elements-ai find pannanum.

// Example:
// Input:
// n = 4
// arr = [1, 2, 1, 3, 4, 3]

// Output:
// 1 3

import java.util.*;
public class P08{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n+2];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }

        for(int i=0;i<arr.length;i++){
            
            boolean iscounted=false;
            for(int k=0;k<i;k++){
                if(arr[i]==arr[k]){

                iscounted=true;
                }
            }
            if(!iscounted){
                for(int j=i+1;j<arr.length;j++){
                       if(arr[i]==arr[j]){
                              System.out.print(arr[i]+" ");
                              break;

                       }
                } 
            }
        }
        sc.close();
    }
}