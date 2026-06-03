package com.linkedlist;

public class MiddleNode {
    public static int middleNode(Node head){
        Node middleNode=head;
        Node end=head;

        if(head == null)
            return -1;
        while (end!=null && end.next!=null){
            middleNode = middleNode.next;
            end=end.next.next;
        }
        return middleNode.data;
    }
}
