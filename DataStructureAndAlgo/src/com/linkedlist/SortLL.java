package com.linkedlist;

public class SortLL {
    public  static Node findMiddleNode(Node head){
        if(head == null || head.next==null){
            return head;
        }
        Node slow=head;
        Node fast= head.next;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;
    }
    public static Node mergeTwoNode(Node head1,Node head2){
        Node dummyNode= new Node(-1);
        Node temp=dummyNode;

        while(head1!=null && head2!=null){
            if(head1.data<=head2.data){
                temp.next=head1;
                head1=head1.next;
            }else{
                temp.next=head2;
                head2=head2.next;
            }
            temp=temp.next;
        }
        if(head1!=null){
            temp.next=head1;
        }else{
            temp.next=head2;
        }
        return dummyNode.next;
    }
    public static Node sortLinkedList(Node head){
        if(head==null || head.next==null){
            return head;
        }
        Node middle=findMiddleNode(head);
        Node right=middle.next;
        middle.next=null;
        Node left=head;
        left=sortLinkedList(left);
        right=sortLinkedList(right);
        return mergeTwoNode(left,right);
    }
}
