package com.linkedlist;

public class RemoveNthFromEnd {
    public static Node removeNthFromEnd(Node head, int k) {
        Node fast=head;
        Node slow = head;
        for(int i=0;i<k;i++){
            fast= fast.next;
        }
        if(fast == null){
            return head.next;
        }
        while(fast.next!=null){
            slow=slow.next;
            fast=fast.next;
        }
        //delete nth node
        slow.next = slow.next.next;

        return head;
    }
}
