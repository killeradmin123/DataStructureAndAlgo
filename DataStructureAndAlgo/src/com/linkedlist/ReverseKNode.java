package com.linkedlist;

public class ReverseKNode {

    public static Node reverseKNode(Node head,int k){
        if(head == null && k==1){
            return head;
        }
        Node temp=head;
        Node prevNode=null;
        Node nextNode=null;
        while(temp!=null){
            Node knode=findKNode(temp,k);
            if(knode == null){
                if(prevNode !=null){
                    prevNode.next=reverse(temp); // here i am reversing remaining node as well if you don't want to reverse the remaining node after the k subgroup just point to temp.
                    break;
                }
            }
            nextNode = knode.next;
            knode.next=null;
            reverse(temp);
            if(temp == head){
                head=knode;
            } else {
                prevNode.next=knode;
            }
            prevNode=temp;
            temp=nextNode;
        }
        return head;
    }

    private static Node reverse(Node temp) {
        Node prev=null;
        while (temp!=null){
            Node front = temp.next;
            temp.next=prev;
            prev=temp;
            temp=front;
        }
        return prev;
    }

    private static Node findKNode(Node temp, int k) {
        k-=1;
        while (temp!=null && k>0){
            temp=temp.next;
            k--;
        }
        return temp;
    }
}
