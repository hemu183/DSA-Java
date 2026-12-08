package com.DsaPatterns;

import java.util.HashMap;

public class Greedy {
    public static void main(String[] args) {
    String s = "a";
        System.out.println(longestPalindrome(s));
    }

    public static int longestPalindrome(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        int longestPalindrome =0;
        for (int i = 0; i < s.length(); i++) {
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        }
        boolean isThereOddFrequency = false;
        for(Integer frequency : map.values()){
            if(frequency%2 ==0){
                longestPalindrome +=frequency;
            }
            else {
                frequency -= 1;
                longestPalindrome += frequency;
                isThereOddFrequency =true;
            }
        }
        if(isThereOddFrequency){
            return longestPalindrome+1;
        }
        else {
            return longestPalindrome;
        }
    }
}
