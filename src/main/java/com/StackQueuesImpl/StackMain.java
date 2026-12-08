package com.StackQueuesImpl;


import com.StacksQueuesPractice.StackPractice;

public class StackMain {
    public static void main(String[] args) throws StackException {
        StackPractice c = new StackPractice();
        String str = "madams";
        for (int i = 0; i < str.length(); i++) {
            c.push(str.charAt(i));
        }
        System.out.println(c.checkPalindrome());

    }
}
