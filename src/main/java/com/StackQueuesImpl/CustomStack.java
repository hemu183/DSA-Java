package com.StackQueuesImpl;

public class CustomStack {
    protected int[] data;
    private static final int default_Size = 10;
    int ptr = -1 ;
    int size = 0;

    public CustomStack() {
        this(default_Size);
    }

    public CustomStack(int size) {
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
    public int pop () throws StackException {
        if (isEmpty()) {
            throw new StackException("stack is empty");
        }
        int a = ptr;
        ptr--;
        return  data[a];
    }

    public int peek () throws StackException {
        if (isEmpty()) {
            throw new StackException("stack is empty");
        }
        return  data[ptr];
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
    public void stackReverse( ){
        int  right = ptr;
        for (int i = 0; i < ptr; i++) {
            if(i < right){
                int temp = data[i];
                 data[i] = data[right];
                 data[right] = temp;
                 right--;
            }
        }

}

//o(n)
    public boolean searchElement(int target){
            for (int i = 0; i <= ptr; i++) {
                if(data[i] == target){
                    return true;
                }
            }
            return false;
        }



}



