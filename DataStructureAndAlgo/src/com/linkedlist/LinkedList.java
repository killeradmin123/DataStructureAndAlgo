package com.linkedlist;

import java.util.Stack;

public class LinkedList {
	Node head;

	//insert a node at the beginning of the linkedList
	public void push(int new_data) {
		Node new_node=new Node(new_data);
		new_node.next=head;
		head=new_node;
	}

	// insert a node at the end of the linkedList
	public void appened(int new_data) {
		Node new_node=new Node(new_data);
		//edge case
		if(head == null) {
			head=new_node;
			return;
		}

		Node last = head;
		while(last.next!=null) {
			last=last.next;
		}
		last.next=new_node;
		new_node.next=null;
	}
	//insert a node after a given node

	public void insertAfter(Node prev_node, int data) {
		if(prev_node == null) {
			System.out.println("The given previous node can not be null");
			return;
		}

		Node new_node=new Node(data);
		new_node.next = prev_node.next;
		prev_node.next=new_node;

	}
	//printing the linkedList
	public void printLinkedList(Node head) {
		Node node=head;
		while(node != null) {
			System.out.print(node.data+" ");
			node=node.next;
		}

	}

	//adding a node after given position
	public void insertAfterPos(Node node, int pos, int data) {
		if(node==null) {
			System.out.println("The given node can not be null");
			return;
		}

		Node new_node=new Node(data);
		Node pos_node=head;
		while(pos!=1) {
			pos_node=pos_node.next;
			pos--;
		}
		new_node.next=pos_node.next;
		pos_node.next=new_node;		
	}

	//Delete a node at the beginning of the node.

	public void delete(Node node) {
		if(node==null) {
			System.out.println("Node is already null, add a value--");
			return;
		}

		Node pointer = head;
		head=pointer.next;
		pointer.next=null;
	}

	//find the length of the linkedList

	public int getCount(Node head) {
		if(head==null)
			return 0;
		int count =1;
		while(head.next!=null) {
			head=head.next;
			count++;
		}
		return count;
	}
	//reverse given linkedList using Stack
	public void reverseLinkedList(Node head) {
		Stack<Integer> stack=new Stack<Integer>();
		Node temp=head;
		while(temp!=null) {
			stack.push(temp.data);
			temp=temp.next;
		}
		temp=head;
		while(!stack.empty()) {
			temp.data=stack.pop();
			temp=temp.next;
		}

	}
	//reverse given linkedList without using extra space
	public void reverseLinkedListV1(Node head) {
		Node prev=null;
		Node temp=head;

		while(temp!=null) {
			Node front=temp.next;
			temp.next=prev;
			prev=temp;
			temp=front;
			head= temp;
		}
	}
	//recursive approach
	public Node reverseLinkedListV2(Node head){
		if(head==null || head.next==null){
			return head;
		}
		Node newHead= reverseLinkedListV2(head.next);
		Node front= head.next;
		front.next=head;
		head.next=null;
		return newHead;
	}
	public int middleNode(Node head) {
		Node slow=head;
		Node fast=head;

		while(fast!=null && fast.next!=null) {
			slow = slow.next;
			fast=fast.next.next;
		}
		return slow.data;
	}

	//int get(int i) will return the value of the ith node (0-indexed). If the index is out of bounds, return -1.
	public int get(int index){
		int i=0;
		Node curr = head;
		while(curr!=null)
		{
			if(i == index){
				return curr.data;
			}
			i++;
			curr=curr.next;
		}
		return -1;
	}

	public Node remove(int index, Node head){
		if(head == null){
			return null;
		}
		Node temp = head;
		if(index ==1){
			head=temp.next;
			temp.next=null;
			return head;
		}
		int i=1;

		while (i < index-1 && temp != null){
			i++;
			temp = temp.next;
		}
		if(temp !=null && temp.next!=null){
			temp.next=temp.next.next;
			return head;
		}
		return null;
	}

}
