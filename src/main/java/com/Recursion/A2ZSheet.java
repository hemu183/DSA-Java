package com.Recursion;


import java.util.Arrays;

public class A2ZSheet {
    public static void main(String[] args) {
      int n = 3;
      printingName(n);
    }

    private static void printingName(int n) {
        if(n == 0){
            return ;
        }
        String s ="hemanth";
        System.out.println(s);
        printingName(n-1);
    }

    public static void reverseArray(int[] arr, int leftIndex, int rightIndex){

        if(leftIndex >= rightIndex || arr == null ){
            return;
        }
        int temp = arr[leftIndex];
        arr[leftIndex] = arr[rightIndex];
        arr[rightIndex] = temp;
        reverseArray(arr,leftIndex+1,rightIndex-1);

        //        time & sapce complexity -n/2 , edge cases ->> arr = null, empty
    }

}
