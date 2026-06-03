package com.linkedlist;

import java.util.Stack;

public class PalindromeLinkedList {
    //this approach will take O(n) extra space
    public static boolean palindromeCheck(Node head){
        Stack<Integer> stack=new Stack<>();
        Node temp=head;
        StringBuilder node= new StringBuilder();
        while(temp!=null){
            node.append(temp.data);
            stack.push(temp.data);
            temp=temp.next;
        }
        System.out.println(stack);
        System.out.println(node);
        StringBuilder node2= new StringBuilder();
        while (!stack.isEmpty()){
            node2.append(stack.pop());
        }
        System.out.println(node2);
        return node.compareTo(node2) == 0;
    }
    public static boolean palindromeCheckLinkedList(Node head){
        if(head == null | head.next == null){
            return true;
        }
        Node slow=head;
        Node fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        Node node2=reverseLinkedList(slow);
        while(head!=null && node2!=null){
            if(head.data !=  node2.data)
                return false;
            head=head.next;
            node2=node2.next;
        }
        return true;
    }
    public static Node reverseLinkedList(Node head){
        if(head ==null || head.next == null){
            return head;
        }
        Node temp=head;
        Node prev=null;
        while(temp!=null){
            Node front=temp.next;
            temp.next=prev;
            prev=temp;
            temp=front;
        }
        return prev;
    }
}
