package com.Arrays;

import java.util.Arrays;
import java.util.HashSet;

public class EasyToMedium {
    public static void main(String[] args) {
        int n =7;
    int [] arr = {1, 1, 0, 1, 1,0,1};

    }

    private static void replaceWithGreatestOnRightOpt(int[] arr) {

        int maxRight = -1;

        for (int i = arr.length - 1; i >= 0; i--) {

            int current = arr[i];

            arr[i] = maxRight;

            if (current > maxRight) {
                maxRight = current;
            }
        }

        System.out.println(Arrays.toString(arr));
    }

    private static void replaceWithGreatestOnRight(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            int greatest = -1;
            for (int j = i+1; j < arr.length; j++) {
                if(arr[j]>greatest){
                    greatest = arr[j];
                }

            }
            arr[i] = greatest;

        }
        System.out.println(Arrays.toString(arr));
    }

    private static void findingDuplicateElements(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            boolean alreadyOccured = false;
            for (int k = 0; k < i; k++) {
                if (arr[i] == arr[k]) {
                    alreadyOccured = true;
                    break;
                }
                if (alreadyOccured) {
                    continue;
                }
            }
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    System.out.print(arr[i] + " ");
                    break;
                }

            }

        }
    }

    private static void findingMissingElementOpt(int[] arr,int n) {
        long originalSum = (n*(n+1))/2;
        int sum = 0;
        for (int i = 0; i <arr.length ; i++) {
           sum+= arr[i];
        }
        System.out.println(originalSum - sum);
    }

    private static void findingMissingElement(int[] arr) {
        for (int i = 1; i <=arr.length+1 ; i++) {
            boolean found = true;
            for (int j = 0; j < arr.length; j++) {
                if(arr[j] == i){
                    found =false;
                    break;
                }
            }
            if(found){
                System.out.println(i);
            }
        }
    }

    private static void checkPalindrome(int[] arr) {
        boolean palindrome =true;

        for (int i = 0, j =arr.length-1; i <j; i++,j--) {
            if (arr[i] != arr[j]) {
                palindrome =false;
                break;
            }}
        if(palindrome){
            System.out.println("palindrome");
        }
        else{
            System.out.println("not a palindrome");
        }


    }

    private static void removeDuplicates(int[] arr, int[] arr1) {
        int index =0;

        for (int i = 0; i < arr.length; i++) {
            boolean alreadyVisited = false;

            for (int k = 0; k < i; k++) {
                if (arr[i] == arr[k]) {
                    alreadyVisited = true;
                    break;
                }
            }
            if(alreadyVisited){
                continue;
            }
            else{
                arr1[index] =arr[i];
                index++;
            }
        }
        for (int j = 0; j < index; j++) {
            System.out.println(arr1[j]);
        }

        }

    private static void countFrequencyOfeachElement(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            boolean alreadyVisited = false;
            for (int j = 0; j <i ; j++) {
                if(arr[j] == arr[i]){
                    alreadyVisited =true;
                    break;
                }
            }
            if(alreadyVisited){
                continue;
            }
            int freq =1;
            for (int k = i+1; k < arr.length; k++) {
                if(arr[i]==arr[k]){
                    freq++;
                }
            }
            System.out.println("frequency"+ arr[i]+ " "+ freq);

        }
    }

    private static void movingNonZeroElementsToRight(int[] arr, int[] arr1) {
        int index = arr.length-1;
        for (int i = 0; i < arr.length; i++) {

        }
    }

    private static void movingNonZeroElementsToLeft(int[] arr,int[] arr1) {
        int index =0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] !=0){
                arr1[index] =arr[i];
                index++;
            }
        }
        System.out.println(Arrays.toString(arr1));
    }

    private static void secondSmallestElement(int[] arr) {
        int smallest;
        int secondSmallest;
        if (arr.length >= 2) {
            if(arr[0]<arr[1]){
            smallest = arr[0];
             secondSmallest = arr[1];
            }
            else{
                smallest = arr[1];
                secondSmallest = arr[0];
            }
            for (int i = 1; i < arr.length; i++) {
                if (smallest > arr[i]) {
                    secondSmallest = smallest;

                    smallest = arr[i];
                } else if (arr[i]<secondSmallest) {
                    secondSmallest =arr[i];

                }
            }
            System.out.println( secondSmallest);
        }
    }

    private static void secondLargestElement(int[] arr) {
        if (arr.length >= 2) {
            int largest = arr[0];
            int secondLargest = arr[1];
            for (int i = 1; i < arr.length; i++) {
                if (largest < arr[i]) {
                    secondLargest = largest;

                    largest = arr[i];
                } else if (arr[i] > secondLargest && arr[i]< largest) {

                    secondLargest = arr[i];
                }
            }
            System.out.println(largest + " " + secondLargest);
        }
        else{
            System.out.println("there is no second element");
    }


    }




}
