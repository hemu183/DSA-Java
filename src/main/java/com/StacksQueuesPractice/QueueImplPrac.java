package com.StacksQueuesPractice;

public class QueueImplPrac<Integer> {
    int [] arr;
    private static final int defaultSize = 10;
    static int front = -1;
    int rear = -1;
    int size = 0;

    QueueImplPrac(){
        this(defaultSize);
    }

     QueueImplPrac(int x){
        this.arr = new int [x];
    }

    void enqueue(int x){
        if(rear == arr.length-1){
            System.out.println("queue is full");
            return;
        }
        if(front ==-1){
            front = 0;
        }
        rear++;
        arr[rear] = x;
        size++;

     }

     int dequeue(){
        if(front == -1){
            System.out.println("queue is empty");
            return -1;
        }
        int a = arr[front];
        front++;
        size--;
        return a;
     }

    int peek() {
        if (front == -1) {
            return -1;
        }

        return arr[front];
    }

    void display(){
        if(front ==-1 && rear == -1){
            System.out.println("queue is empty");
            return;
        }
        for (int i = front; i <rear+1; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    int[] reverse(){
        int x= front;
        int y = rear;
        while(x<y){
                int temp = arr[x];
                arr[x] = arr[y];
                arr[y]= temp;
                x++;
                y--;
            }
        return arr;

    }

    int findMax(){
        int max = arr[front];
        for (int i = front+1; i <rear+1 ; i++) {
            if(arr[i] > max){
                max = arr[i];
            }
        }
        return max;
    }

    int findMin(){
        int min = arr[front];
        for (int i = front+1; i <rear+1 ; i++) {
            if(arr[i] < min){
                min = arr[i];
            }
        }
        return min;
    }

    public QueueImplPrac<Integer> reverseFirstK(QueueImplPrac<Integer> queue, int k){
    int last = k-1;
    int f = front;
    while(f<last){
        int x = arr[f];
        arr[f] = arr[last];
        arr[last] = x;
        f++;
        last--;
    }
    return queue;
    }
}

