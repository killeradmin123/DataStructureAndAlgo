package com.linkedlist;

public class StackUsingLL {
    Node top;
    public void push(int a){
        Node new_node=new Node(a);
        new_node.next=top;
        top=new_node;
    }

    public int pop(){
        if(top == null)
            return -1;
        Node temp=top;
        top=temp.next;
        temp.next=null;
        return temp.data;
    }
}
