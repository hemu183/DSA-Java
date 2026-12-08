package com.Arrays;

import java.lang.annotation.Target;
import java.util.Arrays;
import java.util.HashSet;

public class SS {
    public static void main(String[] args) {
        int[] arr = {1 ,2, 3, 4, 5};
        int n = 3;
        System.out.println(searchElement(arr,n));

    }

    public static String arraySumOpt(int[] arry, int Target) {
        Arrays.sort(arry);
        int i = 0, j = arry.length - 1;
        while (i < j) {
            if (arry[i] + arry[j] == Target) {
                return "yes";
            } else if (arry[i] + arry[j] < Target) {
                i++;
            } else if (arry[i] + arry[j] > Target) {
                j--;
            }

        }
        return "no";
    }

    public static String arraySum(int[] arr1, int Target) {
        for (int i = 0; i < arr1.length; i++) {
            for (int j = i + 1; j < arr1.length; j++) {
                if (arr1[i] + arr1[j] == Target) {
                    return "Yes";
                }
            }
        }
        return "No";
    }

    public static boolean isSorted(int N, int[] arr1) {
        int i = 1;
        while (i < N) {
            if (arr1[i - 1] <= arr1[i]) {
                i++;
            } else {
                return false;
            }

        }
        return true;
    }

    public static int [] bubbleSort(int[] arr1) {

        for (int i = 0; i < arr1.length; i++) {
            boolean isSwapped = false;
            for (int j = 1; j < arr1.length - i; j++) {
                if (arr1[j] < arr1[j - 1]) {
                    int temp = arr1[j];
                    arr1[j] = arr1[j - 1];
                    arr1[j - 1] = temp;
                    isSwapped = true;
                }
            }
            if (!isSwapped) {
                break;
            }
        }
        return arr1;
    }

    public static void sortingAnArray(int[] arr1) {

        int low =0, mid = 0 , high = arr1.length-1;
        while(mid<=high){
            if(arr1[mid] == 0){
                int temp = arr1[mid];
                arr1[mid] = arr1[low];
                arr1[low] = temp;
                low++;
                mid++;
            } else if (arr1[mid] == 1) {
                mid++;
            } else if (arr1[mid] == 2) {
                int temp = arr1[mid];
                arr1[mid] = arr1[high];
                arr1[high] = temp;
                high--;
            }
        }
        }

    public static void DNF(int[] arr1) {

        int low = 0, mid = 0, high = arr1.length - 1;
        while (mid <= high) {
            if (arr1[mid] == 0) {
                int temp = arr1[mid];
                arr1[mid] = arr1[low];
                arr1[low] = temp;
                low++;
                mid++;
            } else {
                mid++;
            }
        }
    }

    public static int majorityElement(int[] arr){
            for (int i = 0; i < arr.length; i++) {
                int count =0;
                for (int j = 0; j < arr.length; j++) {
                    if(arr[i] == arr[j]){
                        count++;
                    }
                }
                if(count>arr.length/2){
                    return arr[i];
                }
            }
            return -1;
        }

    public  static  void removeDuplicates(int[] arr, int[] arr1){
        int index =0;
        for (int i = 0; i < arr.length; i++) {
            boolean isVisited = false;
            for (int k = 0; k < i; k++) {
                if(arr[i] == arr[k]){
                    isVisited = true;
                    break;
                }
            }
            if(isVisited){
                continue;
            }
            else {
                arr1[index] =arr[i];
            }
            for (int j = i+1; j <arr.length ; j++) {
                if(arr[i] == arr[j]){
                    arr1[index] = arr[i];
                    index++;
                    break;
                }
            }

        }
    }

    public static  void rotateLeftArray(int[] arr){
        if (arr.length == 0)
        {
            return;
        }
            int temp = arr[0];

    for (int i = 1; i < arr.length; i++) {
        arr[i-1] = arr[i];
    }
    arr[arr.length-1] = temp;
}

    public static  void rotateLeftArrayByK(int[] arr, int k){
        if (arr.length == 0)
        {
            return;
        }
        int temp1 = arr[arr.length-2], temp2 = arr[arr.length-1];

        for (int i = 0; i < arr.length-k; i++) {
            arr[arr.length-i-1] = arr[arr.length-i-3];
        }
       arr[0] =temp1;
        arr[1] = temp2;

    }

    public static  void moveAllZerosToEnd(int[] arr,int[]arr1){
        int index =0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]!= 0){
                arr1[index] = arr[i];
                index++;
            }
        }
    }

    public static int searchElement(int [] nums,int n){
        for (int i = 0; i < nums.length; i++) {
            if(nums[i] == n){
                return i;
            }
        }
        return -1;
    }

    public static int missingNumberBrt(int[] arr){
        for (int i = 1; i <= arr.length; i++) {
            boolean found = false;
            for (int j = 0; j < arr.length ; j++) {
                if(arr[j]==i){
                    found = true;
                    break;
                }
            }
            if(!found){
                return i;
            }
        }
        return -1;
    }

    // TC && SC : o(n)
    public static int missingNumberBtr(int[] arr) {
        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < arr.length; i++) {
            set.add(arr[i]);
        }
        for (int j = 1; j <= arr.length; j++) {
            if(!set.contains(j)){
                return j;
            }
        }
        return -1;
    }

    // TC : o(n) ,  SC : o(1)
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int ans = 0;
        for (int i = 1; i <= n; i++) {
            ans = ans ^ i;
        }
        for (int i = 0; i < nums.length; i++) {
            ans = ans ^ nums[i];
        }
        return ans;
    }

    public static int maxConsecutiveOnesBrt(int[] arr) {
        int maxCount = 0;
        for (int i = 0; i < arr.length; i++) {
            int count = 0;
            for (int j = i; j < arr.length; j++) {
                if (arr[j] == 1) {
                    count++;
                } else {
                    break;
                }
            }
            maxCount = Math.max(maxCount, count);
        }
        return maxCount;
    }

    public static int maxConsecutiveOnes(int[] arr) {
        int maxCount = 0;
        int count = 0;
        for (int j : arr) {

            if (j == 1) {
                count++;
            } else {
                count = 0;
            }
            maxCount = Math.max(maxCount, count);
        }
        return maxCount;
    }

}
