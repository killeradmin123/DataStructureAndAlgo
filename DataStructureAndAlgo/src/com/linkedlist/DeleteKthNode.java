package com.linkedlist;

public class DeleteKthNode {
    public static Node deleteKthNode(Node head,int k) throws Exception {
        if(k == 1 || head == null){
            throw new Exception("Either the SLL is empty or all the element got deleted!");
        }
        int i=0;
        Node prev=null;
        Node temp=head;
        while(temp!=null){
            i++;
            if(i%k==0){
                prev.next=temp.next;
            }
            prev=temp;
            temp=temp.next;
        }
        return head;
    }
}
