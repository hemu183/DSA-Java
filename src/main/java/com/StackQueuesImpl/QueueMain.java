package com.StackQueuesImpl;

public class QueueMain {
    public static void main(String[] args) throws Exception {
        CustomQueueUsingLinkedList c = new CustomQueueUsingLinkedList();
        c.enqueue(10);
        c.enqueue(20);
        c.enqueue(30);
        c.display();
    }
}
