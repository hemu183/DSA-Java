package com.StacksQueuesPractice;

import com.StackQueuesImpl.StackException;

import java.util.Stack;

public class StackPractice {

    protected int[] data;
    private static final int default_Size = 10;
    int ptr = -1;
    int size = 0;

    public StackPractice() {
        this(default_Size);
    }

    public StackPractice(int size) {
        this.data = new int[size];
    }

    // adding items to the stack
    public boolean push(int element) {
        if (isFull()) {
            return false;
        }
        ptr++;
        data[ptr] = element;
        size++;
        return true;
    }

    //removing items from stack
    public int pop() throws StackException {
        if (isEmpty()) {
            throw new StackException("stack is empty");
        }
        int a = ptr;
        ptr--;
        size--;
        return data[a];
    }

    public int peek() throws StackException {
        if (isEmpty()) {
            throw new StackException("stack is empty");
        }
        return data[ptr];
    }


    public boolean isFull() {
        return ptr == data.length - 1;
    }

    public boolean isEmpty() {
        if (ptr == -1) {
            return true;
        }
        return false;
    }

    // reversing elements in stack -> o(n)
    public void stackReverse() {
        int right = ptr;
        for (int i = 0; i < ptr; i++) {
            if (i < right) {
                int temp = data[i];
                data[i] = data[right];
                data[right] = temp;
                right--;
            }
        }

    }

    //o(n)
    public boolean searchElement(int target) {
        for (int i = 0; i <= ptr; i++) {
            if (data[i] == target) {
                return true;
            }
        }
        return false;
    }

    //String reverse
    public void stringReverse() {
        int right = ptr;
        for (int i = 0; i < ptr; i++) {
            if (i < right) {
                int temp = data[i];
                data[i] = data[right];
                data[right] = temp;
                right--;
            }
        }

    }

    //Palindrome or not
    public boolean checkPalindrome() {
        int right = ptr, left = 0;
        while (left < right) {
            if (data[left] != data[right]) {
                return false;
            } else {
                left++;
                right--;
            }
        }
        return true;
    }

    // tc : o(n), sc: o(n)
    public static boolean isBalanced(String str) throws StackException {
        StackPractice stack =new StackPractice(str.length());
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if(ch == '(' || ch == '{' || ch== '['  ){
                stack.push(ch);
            }
            else{
                if(stack.isEmpty()){
                    return false;
                }
                char top = (char) stack.pop();
                if(ch == ')' && top != '(' || ch == '}' && top !='{'|| ch == ']' && top !='['){
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    //Tc : o(n)^2 , sc : o(n)
    public static String removeDuplicatesBrt(String s) {
        char[] arr = s.toCharArray();
        int length = arr.length;
        int i = 0;
        while (i < length - 1) {
            if (arr[i] == arr[i + 1]) {
                for (int j = i; j < length - 2; j++) {
                    arr[j] = arr[j + 2];
                }
                length -= 2;
                if (i > 0) {
                    i--;
                }
            } else {
                i++;
            }
        }
        return new String(arr, 0, length);
    }

    public String removeDuplicates(String s) {
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (!stack.isEmpty() && stack.peek() == ch) {
                stack.pop();
            } else {
                stack.push(ch);
            }
        }
        StringBuilder result = new StringBuilder();

        while (!stack.isEmpty()) {
            result.append(stack.pop());
        }
        return result.reverse().toString();
    }

    public  static boolean  backspaceCompare(String s, String t){
        Stack<Character> s1 = new Stack<>();
        Stack<Character> s2 = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if(!s1.isEmpty() && ch == '#'){
                s1.pop();
            }
            else{
                s1.push(ch);
            }
        }
        for (int j = 0; j < s.length(); j++) {
            char ch = s.charAt(j);
            if(!s2.isEmpty() && ch == '#'){
                s2.pop();
            }
            else{
                s2.push(ch);
            }
        }
        StringBuilder r1 = new StringBuilder();
        StringBuilder r2 = new StringBuilder();

        while (!s1.isEmpty()) {
            r1.append(s1.pop());
        }
        while (!s2.isEmpty()) {
            r2.append(s2.pop());
        }
        String a =  r1.reverse().toString();
        String b = r2.reverse().toString();
        return a.equals(b);

    }

    //Tc : o(n) , sc : o(n)
    public static int calPoints(String[] operations){
        Stack<Integer> stack = new Stack<>();
       for(String s : operations){
           if(s =="+"){
               int last = stack.pop();
               int sum = last + stack.peek();
               stack.push(last);
               stack.push(sum);
           } else if (s == "D") {
               stack.push(stack.peek()*2);
           } else if (s == "C") {
               stack.pop();
           }

           else{
               Integer x = Integer.parseInt(s);
               stack.push(x);
           }
       }
       int score = 0;
       while (!stack.isEmpty()){
           score += stack.pop();
       }
       return score;
    }
}




