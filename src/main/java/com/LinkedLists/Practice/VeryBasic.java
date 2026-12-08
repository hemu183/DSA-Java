package com.LinkedLists.Practice;


public class VeryBasic {
    private Node head;
    private Node tail;
    int size;

    public boolean searchValues(int target){
        Node temp = head;

        while(temp !=null ){
            if(temp.value == target){
                return true;
            }
            temp = temp.next;
        }
        return  false;
    }

    public int sumNode(){
        Node temp = head;
        int sum =0;
        while(temp !=null ){
          sum+=temp.value;
          temp =temp.next;
    }
        return sum;
    }

    public int totalNodes(){
        int count =0;
        Node temp = head;
        while(temp!= null ){
            count+=1;
            temp = temp.next;
        }
        return count;
    }

    public void insertBegining(int val){
        Node node = new Node( val);
        if(head!=null){
            node.next =head;
            head = node;
            size ++;

        }else {
            head = node;
            tail = head;
            size += 1;
        }
    }

    public void insertEnd(int val) {
    Node node = new Node(val);
    if(head!=null){
        tail.next = node;
        tail = node;
        size ++;
    }else{
        head = node;
        tail = head;
        size+=1;
    }}

    public void displayElements(){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.value + "->");
            temp = temp.next;
        }
        System.out.println("END");
        System.out.println(size);
    }

    public int largestNode(){
        Node temp = head;
        int largest = temp.value;
        Node current = temp.next;
        while(current !=null ){
            if(current.value > largest){
                largest = current.value;
            }
            current = current.next;
        }
        return largest;
    }

    public void insertValue(int val, int target){
        Node node = new Node(val);
        Node temp = head;
        while(temp.value != target){
            temp = temp.next;
        }
        node.next =temp.next;
        temp.next = node;
        size++;



    }

    public void insertAtIndex(int val, int index){
        if(head == null){
            insertBegining(val);
        }
        Node temp = head;
        for (int i = 1; i < index; i++) {
            temp = temp.next;
        }
        Node node = new Node(val);
        node.next = temp.next;
        temp.next = node;
        size++;
    }

    public void deleteFirst(){
     if(head != null){
         head =head.next;
         size --;
     }
    }

    public void deleteEnd(){
        Node temp = head;
        for (int i = 1; i < size-1; i++) {
            temp = temp.next;

        }
        tail = temp;
        tail.next =null;
    }

    public void deleteNode(int val){
        Node temp = head;
        while(temp.next.value != val){
            temp = temp.next;
        }
        temp.next = temp.next.next;
        size --;
    }

    public void deleteNodeindex(int index){
        if(index < 0){
            System.out.println("invalid index");
        }
        else{
            if(index == 0){
            head = head.next;
            size -- ;
        }
        else {
            Node temp = head;
            for (int i = 1; i < index; i++) {
                temp = temp.next;
            }
            temp.next = temp.next.next;
            size--;
        }
    }
    }

    public void updateNodeFirst(int val){
        if(head!=null){
            head.value = val;
        }
        else{
            insertBegining(val);
        }
   }
    public void updateNodeEnd(int val) {
        if (tail != null) {
            tail.value = val;
        } else {
            insertEnd(val);
        }

    }

    public void updateNodevalue(int node,int val) {
        Node temp = head;
        while(temp.value != node){
            temp =temp.next;
        }
        temp.value =val;

    }

    public  void removeDuplicates(){
        Node temp = head;

        while(temp.next!= null){
            if(temp.value == temp.next.value){
                temp.next = temp.next.next;
                size--;
            }
            else{
                temp = temp.next;
            }
        }
        tail = temp;
        tail.next= null;

    }


        public static class Node{
        int value;
        Node next;

        public Node(int value) {
            this.value = value;
        }

    }
}
