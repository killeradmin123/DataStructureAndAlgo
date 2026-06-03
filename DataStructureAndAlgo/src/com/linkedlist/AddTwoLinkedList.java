package com.linkedlist;

public class AddTwoLinkedList {
    public static Node addTwoLists(Node num1, Node num2){
        Node val1=reverseNode(num1);
        Node val2=reverseNode(num2);
        Node result = new Node(-1);
        Node ptr=result;
        int carry=0;
        while(val1!=null || val2!=null || carry!=0){
            int sum=carry;
            if(val1!=null){
                sum+=val1.data;
                val1=val1.next;
            }
            if(val2!=null){
                sum+=val2.data;
                val2=val2.next;
            }
            carry=sum/10;
            sum=sum%10;
            ptr.next=new Node(sum);
            ptr=ptr.next;
        }
        if (carry==1) {
            ptr.next = new Node(1);
        }
        return reverseNode(result.next);
    }

    private static Node reverseNode(Node head) {
        Node temp=head;
        Node prev=null;

        while(temp!=null){
            Node front = temp.next;
            temp.next=prev;
            prev=temp;
            temp=front;
        }
        return prev;
    }
}
