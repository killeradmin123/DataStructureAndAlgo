package com.linkedlist;

public class DeleteEvenNode {
    public static void deleteEvenNode(Node head){
        if(head == null){
            return;
        }
        Node temp= head;
        while(temp!=null && temp.next!=null){
            temp.next = temp.next.next;
            temp=temp.next;
        }
    }
}
