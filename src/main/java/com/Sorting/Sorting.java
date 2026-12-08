package com.Sorting;

import java.util.Arrays;

public class Sorting {
    public static void main(String[] args) {
        int[] arr = {5,3,4,2,1} ;
        selection(arr);
        System.out.println(Arrays.toString(arr));
    }


    public static  void  selection(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            int lastIndex = arr.length-1-i;
            int maxindex = getMaxIndex(arr,0,lastIndex);
            swap(arr,maxindex,lastIndex);
        }
    }

    private static void  swap(int[] arr1, int first, int second){
        int temp = arr1[first];
        arr1[first] = arr1[second];
        arr1[second] = temp;
    }
    private static int getMaxIndex(int[] arr, int start, int end) {
        int max = start;
        for (int i = start; i <= end; i++) {
            if(arr[max] < arr[i]){
                max = i;
            }
        }
        return  max;
    }

    public static void bubble(int[] arr1){

        for (int i = 0; i < arr1.length; i++) {
            boolean isSwapped = false;
            // for each pass the largest elements are moved in to sorted space so we need not to compare so "-i"
            for (int j = 1; j < arr1.length -i; j++) {
                if(arr1[j] < arr1 [j-1]){
                    int temp = arr1[j];
                    arr1[j] = arr1[j-1];
                    arr1[j-1] = temp;
                    isSwapped =true;
                 }
            }
            if(!isSwapped){
                break;
            }
        }
    }
}
