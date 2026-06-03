package com.DoublyLinkedList;

public class Node {
    int data;
    Node prev;
    Node next;
    Node(int x){
        data=x;
        next=null;
        prev=null;
    }
    Node(int x,Node next,Node prev){
        data=x;
        this.next=next;
        this.prev=prev;
    }
}
