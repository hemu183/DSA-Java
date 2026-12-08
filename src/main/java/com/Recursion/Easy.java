package com.Recursion;

public class Easy {
    public static void main(String[] args) {
        int[] arr = {2,1,2,3,2};
        System.out.println(occuranceInArray(arr,0,2));
    }

    public static int occuranceInArray(int[] arr, int index,  int target) {
        int occurance =0;
        if(index == arr.length){
            return 0;
        }
        if(arr[index] == target ){
            occurance+= 1;
        }

        return occurance+ occuranceInArray(arr,index+1,target);
    }

    public static boolean linerSearchArray(int[] arr,int index, int target){
        if(arr[index ] == target){
            return true;
        }
        if(index == arr.length-1){
            return false;
        }
        return  linerSearchArray(arr,index+1,target);
    }


    private static String stringreverse(String s,int index) {
        if(index == s.length()){
            return "";
        }
        char ch = s.charAt(index);
        return stringreverse(s,index+1)+ch;

    }


    private static int maxiumumElementArray(int[] arr, int index, int max) {
        if(index == arr.length-1){
            return max;

        } if(arr[index] > arr[index+1]){
            max = arr[index];
        }
        else{
            max = arr[index+1];
        }

        return maxiumumElementArray(arr,index+1,max);
    }


    private static int arraySum(int[] arr, int index) {
        if(index == arr.length){
            return 0;
        }
        return arr[index] + arraySum(arr,index+1);
    }


    private static boolean sortedArray(int[] arr, int index) {

        if(index == arr.length-1){
            return true;
        } if(arr[index] > arr[index+1]){
            return false;
        }

        return sortedArray(arr,index+1);
    }
}
