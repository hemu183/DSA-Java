package com.StackQueuesImpl;


// adding element first and increasing pointer
public class CustomQueue {
    int [] arr;
    static final int default_size = 10;
     int end = 0;
     int size = 0;

     public  CustomQueue(){
         this(default_size);
     }

     public  CustomQueue(int size){
         this.arr = new int[size];
     }

    public boolean isFull() {
        return end == arr.length;
    }

    private boolean isEmpty(){
        return  end == 0;
    }

     public boolean insert(int element){
         if(isFull()){
             System.out.println("queue is full");
             return false;
         }
         arr[end++] = element;
         size++;
        return  true;
     }

     public int remove() throws Exception{
         if(isEmpty()){
             throw new Exception("no elements are left");
         }
         int removed = arr[0];

         // shift the elements to left
         for (int i = 1; i < end; i++) {
             arr[i-1] = arr[i];
         }
         end --;
         return removed;
     }

    public int front() throws Exception{
        if (isEmpty()) {
            throw new Exception("Queue is empty");
        }
        return arr[0];
    }

    public int rear() throws Exception{
        if (isEmpty()) {
            throw new Exception("Queue is empty");
        }
        return arr[--end];
    }

    public boolean searchElement(int target){
        for (int i = 0; i <= end; i++) {
            if(arr[i] == target){
                return true;
            }
        }
        return false;
    }

    public void display() {
        for (int i = 0; i < end; i++) {
            System.out.print(arr[i] + " <- ");
        }
        System.out.println("END");
    }
}
