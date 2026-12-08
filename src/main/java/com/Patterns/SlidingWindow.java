package com.Patterns;

import static sun.swing.MenuItemLayoutHelper.max;

public class SlidingWindow {
    public static void main(String[] args) {
    int[] arr = new int[]{10, 5, 2, 7, 1, 9};
    int k = 15;
    System.out.println(longestSubarray(arr,k));

    }

    // By picking Up k consecutive elements
    public static int maxSumBrt(int[] arr, int K){
        int maxSum = 0;
        for (int i = 0; i <= arr.length-K; i++) {
            int sum =0;
            for (int j = i; j < i+K; j++) {
                sum += arr[j];
            }
            if(sum > maxSum){
                maxSum = sum;
            }
        }
        return maxSum;
    }

    /*By picking Up k consecutive elements
    bottleneck - recalculated the entire sum for every window.
    condition that made optimization possible - every new window overlaps with the previous window
    by K - 1 elements.
    */
    public static int maxSum(int[] arr, int K){
        if (arr == null || K <= 0 || K > arr.length) {
            return -1;
        }
        int maxSum = 0,sum =0;
        int l = 0, r = K-1;

        for (int i = l; i <= r; i++) {
            sum += arr[i];
        }
        maxSum =sum;
        while(r < arr.length-1){
           sum = sum - arr[l];
           l++;
           r++;
           sum = sum +arr[r];
           if(maxSum < sum){
               maxSum = sum;
           }
        }
        return maxSum;
    }


    public static int longestSubarrayBrt(int[] arr, int k) {
        int maxLength = 0;
        for (int i = 0; i < arr.length; i++) {
            int sum = 0;
            for (int j = i; j < arr.length; j++) {
                sum += arr[j];
                if(sum <= k){
                    maxLength = Math.max(maxLength, j-i+1);
                }
                else {
                   break;
                }
            }
        }
        return maxLength;
    }

    public static int longestSubarray(int[] arr, int k) {
        int l=0,r=0,sum =0;
        int maxLength = 0;
        while(r < arr.length){
            sum+=arr[r];
            if(sum>k){
                sum-= arr[l];
                l++;
                if(sum<=k){
                    maxLength =Math.max(r-l+1,maxLength);
                }
            }
            r++;
        }
        return maxLength;
    }

}
