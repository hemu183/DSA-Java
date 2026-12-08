package com.LinkedLists.Implementation;

public class DLL {
    private Node head;
    private Node tail;
    private int size;

    public void insertFirst(int val){
        Node node = new Node(val);
        node.prev = null;
        node.next = head;
        if(head!=null){
            head.prev = node;
        }
        head =node;
        size+=1;
    }

    public void display(){
        Node temp =head;
        while(temp!=null){
            System.out.print(temp.value + "->");
            temp = temp.next;
        }
        System.out.println("END");
        System.out.println(size);
    }


   public class Node{
        private int value;
        private Node next;
        private Node prev;

        public Node(int value, Node prev, Node next) {
            this.value = value;
            this.prev = prev;
            this.next = next;
        }

        public Node(int value) {
            this.value = value;
        }
    }
}
