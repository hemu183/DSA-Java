package com.StacksQueuesPractice;



import static com.StacksQueuesPractice.QueueImplPrac.front;

public class QueuePractice {
    public static void main(String[] args) {
        QueueImplPrac<Integer> q1 = new QueueImplPrac<>();
        q1.enqueue(10);
        q1.enqueue(15);
        q1.enqueue(20);
        q1.enqueue(25);

        QueueImplPrac<Integer> q = new QueueImplPrac<>(6);
        q1.enqueue(10);
        q1.enqueue(15);
        q1.enqueue(20);
        q1.enqueue(25);
        System.out.println( removeEvenElements(q1,q));
    }

    public static QueueImplPrac<Integer> moveFirstToRear(QueueImplPrac<Integer> queue) {
        int x = QueueImplPrac.front;
        int[] arr1 = queue.arr;
        for (int i = x; i < queue.rear; i++) {
            int z = arr1[i];
            arr1[i] = arr1[i + 1];
            arr1[i + 1] = z;

        }
        return queue;
    }

    public static QueueImplPrac<Integer> removeEvenElements(QueueImplPrac<Integer> queue) {
        int index = 0;
        int x = front;
        for (int i = x; i < queue.rear; i++) {
            if (queue.arr[i] % 2 != 0) {
                queue.arr[index] = queue.arr[i];
                index++;

            }
        }
        queue.size = index - front;
        queue.rear = index - 1;
        return queue;
    }

    public static boolean removeEvenElements(QueueImplPrac<Integer> queue, QueueImplPrac<Integer> queue1) {
    if(queue.equals(queue1)){
        return true;
    }
    else{
        return false;
    }
    }
}