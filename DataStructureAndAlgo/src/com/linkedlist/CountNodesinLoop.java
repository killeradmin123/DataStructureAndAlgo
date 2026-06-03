package com.linkedlist;

public class CountNodesinLoop {
    public static int countNodesinLoop(Node head){
        if(head == null){
            return 0;
        }
        Node slow = head;
        Node fast= head;
        while(slow!=null && fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            if(slow == fast){
                return countNode(slow);
            }
        }
        return 0;
    }

    private static int countNode(Node slow) {
        int count =1;
        Node cur=slow;
        while(cur.next!=slow){
            count++;
            cur=cur.next;
        }
        return count;
    }
}
