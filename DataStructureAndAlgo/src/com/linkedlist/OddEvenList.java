package com.linkedlist;
//Given a link list, modify the list such that all the even numbers appear before all the odd numbers in the modified list.
//        The order of appearance of numbers within each segregation should be the same as that in the original list.
//Input: Linked list: 17->15->8->9->2->4->6
//        Output: 8->2->4->6->17->15->9
public class OddEvenList {
    public static Node oddEvenList(Node head){
        if(head == null){
            return head;
        }

        Node dummyEven = new Node(-1);
        Node dummyOdd = new Node(-1);
        Node even=dummyEven;
        Node odd=dummyOdd;

        while(head!=null){
            if(head.data%2==0){
                even.next= head;
                even=even.next;
            } else{
                odd.next=head;
                odd=odd.next;
            }
            head= head.next;
        }
        odd.next=dummyEven.next;
        even.next=null;

        return dummyOdd.next;
    }
}
