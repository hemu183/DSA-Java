package com.LinkedLists.Implementation;

public class LL {
    private Node head;
    private Node tail;
    private int size;



    public void delete(int index){
        if(index == 0){
            deleteFirst();
        } else if (index == size-1) {
            deleteLast();
        }
        Node previousNode = find(index-1);
        previousNode.next = previousNode.next.next;
        size--;

    }

    public void deleteLast(){
       Node secondLast = get();
       secondLast.next = null;
       tail = secondLast;
       size--;

    }

    public Node find(int index){
        Node temp = head;
        for (int i = 0; i <index; i++) {
            temp = temp.next;
        }
        return temp;
    }

    public Node get(){
        Node temp = head;
        for (int i = 1; i <size-1; i++) {
            temp = temp.next;
        }
        return temp;
    }

    public int deleteFirst(){
        int value = head.value;
        head = head.next;
        if(head == null){
            tail = null;
        }
        size--;
        return  value;
    }

    public void insert(int val,int index){
        Node temp = null;
        if(index == 0){
            insertFirst(val);
        } else if (index == size) {
            insertLast(val);
        }
        temp = head;
        for (int i = 1; i < index; i++) {
            temp = temp.next;

        }
        Node node = new Node(val, temp.next);
        temp.next = node;
        size++;

    }

    public void displayElements(){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.value + "->");
            temp = temp.next;
        }
        System.out.println("END");
        System.out.println(size);

    }

    public void insertLast(int val){
        if(tail == null){
            insertFirst(val);
            return;
        }
        Node node = new Node(val);
        tail.next = node;
        tail =node;
        size++;

    }

    public void insertFirst(int val){
        Node n1 = new Node(val);
        n1.next = head;
        head = n1;

        if(tail ==null){
            tail = head;
        }
        size +=1;

    }

    public static LL mergeTwoSortedLinkedLists(LL First, LL Second){
        Node first = First.head;
        Node second = Second.head;
        LL ans =new LL();
        while(first!=null && second!=null){
            if(first.value < second.value){
                ans.insertLast(first.value);
                first = first.next;

            }
            else{
                ans.insertLast(second.value);
                second = second.next;
            }
        }
        while(first!=null){
            ans.insertLast(first.value);
            first = first.next;
        }
        while(second!=null){
            ans.insertLast(second.value);
            second = second.next;
        }
        return  ans;
    }

    public static class Node{
        private int value;
        private Node next;

        public Node(int value) {
            this.value = value;
        }

        public Node(int value, Node next) {
            this.value = value;
            this.next = next;
        }
    }
}
