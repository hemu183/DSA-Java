package com.LinkedLists;

import com.LinkedLists.Implementation.LL;

public class Main {
    public static void main(String[] args) {
        LL l1 = new LL();
        LL l2 = new LL();

        l1.insertLast(1);
        l1.insertLast(2);
        l1.insertLast(4);

        l2.insertLast(1);
        l2.insertLast(3);
        l2.insertLast(4);

        LL ans = LL.mergeTwoSortedLinkedLists(l1,l2);
        ans.displayElements();
    }

}
