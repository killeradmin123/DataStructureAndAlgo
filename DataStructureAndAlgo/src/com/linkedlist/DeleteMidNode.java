package com.linkedlist;

public class DeleteMidNode {
    public static void deleteMidNode(Node head) throws Exception {
        if(head == null){
            throw new Exception("Empty SLL can not be deleted");
        }
        if(head.next == null){
            throw new Exception("There was only one node so return null"+ null);
        }
        Node middleNode=head;
        Node end=head;
        Node prevMid=null;
        while (end!=null && end.next!=null){
            prevMid=middleNode;
            middleNode = middleNode.next;
            end=end.next.next;
        }
        System.out.println("mid node to be deleted-> "+middleNode.data);
        if(prevMid!=null) {
            prevMid.next=prevMid.next.next;
        }
    }
}
