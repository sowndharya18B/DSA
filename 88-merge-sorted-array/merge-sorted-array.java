class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int k=0;
        for(int i=0;i<m;i++){
            nums1[k]=nums1[i];
            k++;
            //nums1[1,2,3]
        }
        for(int i=0;i<n;i++){
            nums1[i+m]=nums2[i];
            //nums1[1,2,3,2,5,6]
        }
        Arrays.sort(nums1);
    }
}


// package com.example;
// import java.util.Arrays;
// import java.util.Scanner;
// class Solution {
//     public void merge(int[] nums1, int m, int[] nums2, int n) {
//         for (int i = 0; i < n; i++) {
//             nums1[m + i] = nums2[i];
//         }
//         Arrays.sort(nums1);
//     }
// }
// public class Main {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter m: ");
//         int m = sc.nextInt();
//         System.out.print("Enter n: ");
//         int n = sc.nextInt();
//         int[] nums1 = new int[m + n];
//         int[] nums2 = new int[n];
//         System.out.println("Enter nums1 elements:");
//         for (int i = 0; i < m; i++) {
//             nums1[i] = sc.nextInt();
//         }
//         System.out.println("Enter nums2 elements:");
//         for (int i = 0; i < n; i++) {
//             nums2[i] = sc.nextInt();
//         }
//         Solution obj = new Solution();
//         obj.merge(nums1, m, nums2, n);
//         System.out.println("Merged Array: " + Arrays.toString(nums1));
//         sc.close();
//     }
// }
