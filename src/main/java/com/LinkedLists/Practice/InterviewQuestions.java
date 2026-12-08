package com.LinkedLists.Practice;

import com.LinkedLists.Implementation.LL;

import java.util.List;

public class InterviewQuestions {
    static ListNode head;
    ListNode tail;

    public ListNode middleNode(ListNode head) {
        ListNode fast = head;
        ListNode slow = head;
        while (fast != null && fast.next!=null) {
            fast = fast.next.next;
            slow = slow.next;
        }
        return slow;
    }

    public ListNode middleNode1(ListNode head) {
        ListNode temp = head;
        ListNode t1 = head;
        int length=0 ;
        while (temp!= null) {
            temp = temp.next;
            length ++;
        }
        int middle = length/2;
        for (int i = 0; i < middle; i++) {
            t1 =t1.next;
        }


        return t1;
    }


    public boolean isHappy(int n) {
        int fast = n;
        int slow = n;
        do{
            slow = squareNumber(slow);
            fast = squareNumber(squareNumber(fast));
        }
        while(fast != slow);
        if(slow==1){
            return  true;
        }
        return  false;
    }

    private int squareNumber(int Number) {
    int ans = 0;
    while(Number >0){
        int rem = Number %10;
        ans+=rem*rem;
        Number /= 10;
    }
    return ans;

    }

    public ListNode detectCycle(ListNode head){
        ListNode fast = head;
        ListNode slow = head;
        int length =0;

        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;
            if (fast == slow) {
                length = lengthOfTheCycle(slow);
                break;
            }
        }
        if(length == 0){
            return null;
        }

        ListNode f = head;
        ListNode s = head;
        while(length>0){
            s = s.next;
            length--;
        }
        while (f!=s){
        f = f.next;
        s= s.next;
        }
        return  f;
        }


    public int lengthOfTheCycle(ListNode head){
        ListNode fast= head;
        ListNode slow = head;
        while (fast!=null && fast.next!=null){
            fast = fast.next.next;
            slow = slow.next;
            if(fast == slow){
                ListNode temp =slow;
                int length =0;
                do{
                    temp = temp.next;
                    length++;
                }
                while (temp!=slow);
                return  length;
            }
        }
        return  0;
    }

    public boolean hasCycle(ListNode head) {
        ListNode fast = head;
        ListNode slow = head;

        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;
            if (fast == slow) {
                return true;
            }
        }
        return false;
    }

    public void recursiveReverse(ListNode temp){
        if(temp == tail){
            head = tail;
            return;
        }
        recursiveReverse(temp.next);
        tail.next = temp;
        tail = tail.next;
        tail.next=null;

    }

    public ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        ListNode next = head.next;
        while(next!= null && next.next!= null){
            curr.next = prev;
            prev  = curr;
            curr = curr.next;
            next = next.next;
        }
        return  head;
    }


    public static ListNode reverseMiddle(ListNode head, int left, int right){
        ListNode curr = head, prev = null ;
        int position = 1;
        while (position <left){
            prev = curr;
            curr = curr.next;
             position ++;
        }
        ListNode Last = prev;
        ListNode newEnd = curr;
        ListNode next = curr.next;

        while(position <= right){
            curr.next = prev;
            prev = curr;
            curr =next;
           if(next!= null){
               next = next.next;
           }
          position++;
        }
        Last.next = prev;
        newEnd.next = curr;
        return head;
    }

    public boolean isPalindrome(ListNode head) {
    ListNode mid = middleNode(head);
    ListNode secondHead = reverseList(mid);
    ListNode reReverse = secondHead;
    while(head !=null && secondHead !=null ){
        if(head.val != secondHead.val){
            break;
        }
        head = head.next;
        secondHead = secondHead.next;
    }
        reverseList(reReverse);
        return head == null || secondHead == null;
    }


    public void insertLast(int val){
        if(tail == null){
            insertFirst(val);
            return;
        }
        ListNode node = new ListNode(val);
        tail.next = node;
        tail =node;

    }

    public void insertFirst(int val){
        ListNode n1 = new ListNode(val);
        n1.next = head;
        head = n1;
        if(tail ==null){
            tail = head;
        }

    }
    public static void displayElements(){
        ListNode temp = head;
        while(temp!=null){
            System.out.print(temp.val + "->");
            temp = temp.next;
        }
        System.out.println("END");

    }


    public static void main(String[] args) {
       InterviewQuestions l1 = new InterviewQuestions();
       l1.insertLast(1);
        l1.insertLast(2);
        l1.insertLast(3);
        l1.insertLast(4);
        l1.insertLast(5);


        head = reverseMiddle(head, 2, 4);

        displayElements();
    }

    static class ListNode {
        int val;
        ListNode next;

        public ListNode() {
        }

        ListNode(int x) {
            val = x;
            next = null;
        }
}
}
