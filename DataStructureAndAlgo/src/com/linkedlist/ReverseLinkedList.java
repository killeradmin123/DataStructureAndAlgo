package com.linkedlist;

public class ReverseLinkedList {
    public static Node reverseLinkedList(Node head){

        Node prev=null;
        Node temp = head;
        System.out.println();
        while(temp!=null) {
            Node front = temp.next;
            temp.next = prev;
            prev = temp;
            temp=front;
            head=temp;
        }
        return prev;
    }
}
