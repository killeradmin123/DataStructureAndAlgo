package com.linkedlist;

public class ReverseBetween {
    public static Node reverse(Node temp){
        Node prev=null;
        while(temp!=null){
            Node front=temp.next;
            temp.next=prev;
            prev=temp;
            temp=front;
        }
        System.out.println(prev.data);
        return prev;
    }
    public static Node reverseBetween(int a, int b, Node head) {
        if(head == null || a==b){
            return head;
        }
        Node curPrev=null;
        Node temp= head;
        b=b-a;
        while(a>1){
            curPrev=temp;
            temp=temp.next;
            a--;
        }
        Node cur=temp;
        while(temp.next!=null && b>0){
            temp = temp.next;
            b--;
        }
        Node tempNext=temp.next;
        temp.next = null;
        System.out.println("a->"+cur.data+"  b->"+temp.data);
        Node revNode=reverse(cur);
        System.out.println(tempNext.data);
        cur.next=tempNext;
        System.out.println(curPrev.data);
        curPrev.next=revNode;
        System.out.println(head.data);
        return head;
    }
}
