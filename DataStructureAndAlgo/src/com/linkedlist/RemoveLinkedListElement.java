package com.linkedlist;

//https://leetcode.com/problems/remove-linked-list-elements/description/
public class RemoveLinkedListElement {
    public static Node removeElements(Node head, int val) {
        //checking if the head is matching with value that need to be deleted, will jump the head node to the next node.
        while (head != null && head.data == val) {
            head = head.next;
        }
        Node temp = head;
        while (temp != null && temp.next != null) {
            if (temp.next.data == val) {
                temp.next = temp.next.next;
            } else {
                temp = temp.next;
            }
        }
        return head;
    }
}
