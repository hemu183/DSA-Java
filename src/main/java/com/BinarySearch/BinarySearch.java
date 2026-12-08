package com.BinarySearch;

public class BinarySearch {

    public static void main(String[] args) {
        int [] arr = {1,2,3,4,5,6,7,8,9,10};
        int target = 7;
       int output =  binarySearch(arr,target);
        System.out.println(output);
    }

    private static int binarySearch(int[] arr1, int target) {
        int start = 0;
        int end = arr1.length-1;
        int mid = 0;
         while (start <= end){
             mid = start + (end-start)/2;
             if(target < arr1[mid]){
                 end = mid-1;
             } else if (target > arr1[mid]) {
                 start = mid+1;
             }
             else {
                 return  mid;
             }
         }
         return  -1;
    }


}
