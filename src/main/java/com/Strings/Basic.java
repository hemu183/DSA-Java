package com.Strings;

import java.util.Arrays;

public class Basic {
    public static void main(String[] args) {
        String s ="Java is very easy";

        numberOfWords(s);
    }

    private static void numberOfWords(String s) {
        int words =1;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if(ch == ' '){
                words++;
            }
        }
        System.out.println(words);
    }

    private static void removingSpacesOptml(String s,StringBuilder sb) {
        for (int i = 0; i <s.length() ; i++) {
            char ch = s.charAt(i);
            if(ch != ' '){
            sb.append(ch);
        }
    }
        System.out.println(sb.toString());
    }

    private static void occuranceOfACharacterOptml(String s,char c) {
        int count= 0;
        for (int i = 0; i < s.length(); i++) {
            char ch =s.charAt(i);
            if(c == ch){
                count++;
            }

        }
        System.out.println(count);
    }

    private static void palindromeOptml(String s) {
        boolean isPalindrome = true;
        for (int i = 0,j=s.length()-1; i < j; i++,j--) {
            if(s.charAt(i) != s.charAt(j)){
                isPalindrome =false;
                break;
            }
        }
            if(isPalindrome){
                System.out.println("palindrome");
            }
            else{
                System.out.println("not a palindrome");
            }

        }


    private static void palindrome(String s,String s1) {
        for (int i = s.length()-1; i >=0; i--) {
            char ch = s.charAt(i);
            s1 += ch;

        }
        if(s.equals(s1)){
            System.out.println("palindrome");
        }
        else {
            System.out.println("not a palindrome");
        }
    }

    private static void StringCompare(String s, String h1) {
        System.out.println(s.equals(h1));
    }

    private static void pritingEachCharacter(String s) {
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            System.out.println(ch);
        }
    }

    private static void lengthOfString(String s) {
        System.out.println(s.length());
    }


}

