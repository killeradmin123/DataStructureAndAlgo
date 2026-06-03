package com.linkedlist;
//write a code that return the head of LL that merge two given sorted LL in sorted order.
public class MergeTwoLL {
    public static Node mergeTwoList(Node node1,Node node2){
        if(node1==null){
            return node2;
        }
        if(node2 == null){
            return node1;
        }
        Node dummy=new Node(-1);
        Node temp=dummy;
        while(node1!=null && node2!=null){
            if(node1.data<=node2.data){
                temp.next=new Node(node1.data);
                temp=temp.next;
                node1=node1.next;
            }else{
                temp.next=new Node(node2.data);
                temp=temp.next;
                node2=node2.next;
            }
        }
        if(node1!=null){
            temp.next=node1;
        }
        if(node2!=null){
            temp.next=node2;
        }
        return dummy.next;
    }
}

//node1  4->3->1
//node2  2->5

//1->2->3->3->5