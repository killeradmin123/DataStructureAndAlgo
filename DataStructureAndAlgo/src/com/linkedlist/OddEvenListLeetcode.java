package com.linkedlist;
//Given the head of a singly linked list,
//group all the nodes with odd indices together followed by the nodes with even indices, and return the reordered list.
public class OddEvenListLeetcode {
    public static Node oddAndEvenLinkedList(Node head){
        if(head == null){
            return head;
        }
        Node dummyOdd = new Node(-1);
        Node dummyEven = new Node(-1);
        Node even=dummyEven;
        Node odd= dummyOdd;
        int count=0;
        while(head!=null){
            if(count%2==0){
                even.next= head;
                even=even.next;
            } else{
                odd.next=head;
                odd=odd.next;
            }
            count++;
            head=head.next;
        }
        even.next=dummyOdd.next;
        odd.next=null;
        return dummyEven.next;
    }
}
