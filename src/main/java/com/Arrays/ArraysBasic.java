package com.Arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class ArraysBasic {
    public static void main(String[] args) {

        Object obj = 30;
        String s = (String)obj;


    }

    private static void secondLargestElementWithoutUsingSort(int[] arr) {
        int temp = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i+1; j < arr.length; j++) {
                if (arr[i] > arr[j]) {
                    temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }

        }
        System.out.println(arr[arr.length-2]);
    }

    private static void secondLargestElement(int[] arr) {
        Arrays.sort(arr);
        System.out.println(arr[arr.length-2]);

    }

    private static String checkSortedArray1(int[] arr) {
        for (int index = 0; index < arr.length-1; index++) {
            if(arr[index] > arr[index+1]){
                return "not sorted";
            }
        }
        return "sorted";
    }

    private static String checkSortedArray(int[] arr) {
        for (int i =0,j=1; i <arr.length &&j<arr.length ; i++,j++) {
            if(arr[i] > arr[j]){
                return "Not sorted";
            }
        }
        return "sorted";
    }

    private static void CcopyArr(int[] arr, int[] arr1) {
        for (int i = 0, j=0; i <arr.length ; i++,j++) {
            arr1[j] = arr[i];
        }
    }

    private static void reverseArrayUsingSwap(int[] arr) {
        int temp;
        for (int i = 0, j= arr.length-1; i<arr.length/2;i++, j--) {
        temp =arr[i];
        arr[i] = arr[j];
        arr[j] = temp;

        }
  }

    private static void elementsAtEvenAndOddIndices(int[] arr) {
        System.out.println("even Index:");
        for (int i = 0; i < arr.length; i++) {
            if(i%2 == 0){
                System.out.print(arr[i]+" ");
            }
        }
        System.out.println();
        System.out.println("odd Index:");
        for (int i = 0; i <arr.length ; i++) {
            if(i%2 != 0){
                System.out.print(arr[i]+" ");
            }
        }
    }

    private static void reverseArray(int[] arr, int[] arr1) {
        for (int i = 0; i < arr.length; i++) {

            arr1[arr1.length-i-1]= arr[i];
       }
        System.out.println(Arrays.toString(arr1));
    }

    private static void positiveNegativeZero(int[] arr) {
        int positive=0;
        int negative=0;
        int zero =0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>0){
                positive+=1;
            } else if (arr[i]<0) {
                negative+=1;
            }
            else {
                zero+=1;
            }
        }
        System.out.println(positive);
        System.out.println(negative);
        System.out.println(zero);
    }

    private static void evenOdd(int[] arr) {
        int even=0;
        int odd=0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]%2==0){
                even+=1;
            }
            else {
                odd += 1;
            }
        }
        System.out.println(even);
        System.out.println(odd);
    }

    private static int returnIndex(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] == target){
                return i;
            }
        }
        return -1;
    }

    private static int occurance(int[] arr, int key) {
        int occ= 0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] == key){
                occ +=1;
            }
        }
        return occ;
    }

    private static String linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] == target){
                return "Found";
            }
        }
        return "not found";
    }

    private static int largestElement(int[] arr1) {
        int largest = arr1[0];
        for (int i = 1; i < arr1.length; i++) {
            if(arr1[i]>largest){
                largest = arr1[i];
            }
        }
        return largest;
    }

    private static int smallestElement(int[] arr1){
        int smallest = arr1[0];
        for (int i = 1; i <arr1.length ; i++) {
            if(arr1[i]<smallest){
                smallest= arr1[i];
            }
        }
        return smallest;
    }

    private static int sumArray(int[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        return sum;
    }

    private static void average(int[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        System.out.println(sum / arr.length);
    }

    public static void printArray(int[] arr1){
        for (int i = 0; i < arr1.length; i++) {
            System.out.println(arr1[i]);
        }
    }

    public static int[] twoSum(int[] nums, int target) {
        for(int i =0; i<nums.length; i++){
            for(int j = i+1; j<nums.length;j++){
                if(nums[i]+nums[j] == target){
                    return new int[]{i,j};
                }
            }
        }
        return new int []{-1,-1};
    }


}


