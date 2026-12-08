package com.StacksQueuesPractice;

import com.StackQueuesImpl.StackException;

import java.util.Stack;

public class StackMain {
    public static void main(String[] args) throws StackException {
        StackMain.generateBinaryNumber(5);
    }

    public static void generateBinaryNumber(int N){
        Stack<Integer> s = new Stack<>();
        for (int i = 1; i <=N; i++) {
            int n =i;
            while(n>0){
                int x = n%2;
                s.push(x);
                n = n/2;
            }
        while(!s.isEmpty()){
            System.out.print(s.pop());
        }
            System.out.println();
        }
    }
}
