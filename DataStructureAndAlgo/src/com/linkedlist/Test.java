package com.linkedlist;

class Test{
    public static void main(String[] args) throws Exception {
        LinkedList l1=new LinkedList();
        l1.appened(1);
        l1.appened(3);
        l1.appened(5);
        l1.appened(7);
        l1.appened(50);
        l1.printLinkedList(l1.head);
        System.out.println();
        new LinkedList().printLinkedList(ReverseBetween.reverseBetween(2,4,l1.head));
//        LinkedList l2=new LinkedList();
//        l2.appened(2);
//        l2.appened(13);
//        l2.appened(17);

//        l2.printLinkedList(l2.head);
//        System.out.println();
//        System.out.println("Linked List after merging two LL in sorted order.");
////       l1.printLinkedList(OddEvenList.oddEvenList(l1.head));
//        new LinkedList().printLinkedList(MergeTwoLL.mergeTwoList(l1.head,l2.head));
    }
}