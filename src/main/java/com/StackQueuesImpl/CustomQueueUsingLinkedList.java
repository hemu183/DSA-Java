package com.StackQueuesImpl;

public class CustomQueueUsingLinkedList {

    class Node {
            int data;
            Node next;

            Node(int data) {
                this.data = data;
                this.next = null;
            }
        }
/* head -> front , tail -> rear
 we are maintaining head and tail i.e two pointers in order to maintain order 1 i.e O(1) for insertion and deletion
 instead of temp variable.

 *  */
        Node front;
        Node rear;

        // Add element
        void enqueue(int x) {
            Node newNode = new Node(x);
            if (rear == null) {
                front = rear = newNode;
                return;
            }
            rear.next = newNode;
            rear = newNode;
        }

        // Remove element
        int dequeue() {
            if (front == null) {
                return -1;
            }
            int value = front.data;
            front = front.next;

            if (front == null) {
                rear = null;
            }
            return value;
        }

        // Get front element
        int peek() {
            if (front == null) {
                return -1;
            }
            return front.data;
        }

        // Check empty
        boolean isEmpty() {
            return front == null;
        }

        void display(){
           Node temp = front;
           while(temp.next!=null){
               System.out.println(temp.data);
               temp = temp.next;
           }
        }

    }

