package com.linkedlist;

import java.util.Stack;
//space complexity is O(n) because it is the stack to store the value
public class SumOfLastNnodes {
    public static int sumOfLastN_Nodes(Node head,int n){
        if(head == null){
            return 0;
        }
        int sum=0;
        Stack<Integer> s =new Stack<Integer>();
        while(head!=null){
            s.push(head.data);
            head=head.next;
        }
        while(n>0){
            sum+=s.pop();
            n--;
        }
        return sum;
    }
    //without using any extra space
    //approach: here first we are moving the temp pointer to n nodes and then simultaneously
    // moving both temp and head pointer until temp reaches to null, at this point we will be having
    // head pointer at last nth nodes
    public  static int sumOfLastN_NodesV1(Node head,int n){
        int sum=0;
        Node temp=head;
        while(n>0){
            temp = temp.next;
            n--;
        }
        while(temp!=null || head!=null){
            if(temp!=null){
                temp=temp.next;
                head=head.next;
            } else{
                sum+=head.data;
                head=head.next;
            }
        }
        return sum;
    }
}
