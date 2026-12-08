package com;

import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

public class StringPrac {
    public static void main(String[] args) {
        String s = "Java";
        String s1 =s;

        s = s + " Programming";

        System.out.println(s);
        System.out.println(s1);
    }

    private static boolean findChar(Character ch,String str) {
if(str.toLowerCase().charAt(0) == ch.charValue()){
    return true;
}
return false;
    }

    private static String findWord(String str, String str1) {
        for(int i=0;i<str.length();i++){
            boolean match = true;

            for(int j =0 ;j<str1.length();j++){
                if(str.charAt(i+j) == str1.charAt(j) ){
                    match = true;
                }
                else{
                    match = false;
                    break;
                }

            }
            if(match){
                return "Found";
            }
        }
        return "not found";
    }

    private static String Concat(String str, String str1) {
        String con = str + str1;
        return con;
    }

    private static String checkEmpty(String st) {
        if(st.isEmpty()){
            return "empty";
        }
        return "not empty";
    }

    private static void lastIndex(String str) {
        System.out.println(str.charAt(str.length()-1));
    }

    private static void firstChar(String str) {
        for(int i=0;i<1;i++ ){
            System.out.println(str.charAt(i));
        }

    }

    private static void printingStr(String str) {
        for(int i =0;i<str.length();i++){
            System.out.println(str.charAt(i));
        }
    }

    private static Boolean comparingTwoStr(String str, String str1) {
        if(str == str1){
            return true;
        }
        return false;
    }

    private static Boolean comparingToStr(String x,String y) {
        if(x.equals(y)){
            return true;
        }
        return false;
    }


    public static String lowerCaseOfStr(String s4){
        String s = s4.toLowerCase();
        return s;
    }

    public static String upperCaseOfStr(String s3){
      String s =  s3.toUpperCase();
        return s;
    }


    // finding length
    public  static int lengthOfStr(String s2) {
        int a = s2.length();
        return a;
    }

    // returning user input
    public static String PrntStr(String s1) {
        return s1;
    }


}
