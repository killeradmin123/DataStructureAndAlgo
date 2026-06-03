package com.linkedlist;

import static com.linkedlist.RemoveNthFromEnd.removeNthFromEnd;

public class Main {

	public static void main(String[] args) {
		LinkedList linkedList= new LinkedList();
		linkedList.push(10);
		linkedList.push(20);
		linkedList.push(30);
		linkedList.push(40);
		linkedList.push(50);
		linkedList.printLinkedList(linkedList.head);
		System.out.println();
		removeNthFromEnd(linkedList.head,3);
//		linkedList.remove(1,linkedList.head);

		linkedList.printLinkedList(linkedList.head);
//		System.out.println("Created Linked List is : ");
//		linkedList.printLinkedList();
//
//		linkedList.appened(60);
//		System.out.println("After Adding a node at the end:");
//
//		linkedList.printLinkedList();
//		System.out.println("inserting a node after : ");
//		linkedList.insertAfter(linkedList.head.next, 100);
//		linkedList.printLinkedList();
//		System.out.println("Insert a node after certain position: ");
//		linkedList.insertAfterPos(linkedList.head, 2, 80);
//		linkedList.printLinkedList();
//		System.out.println("Deleting first node--");
//		linkedList.delete(linkedList.head);
//		linkedList.printLinkedList();
//		linkedList.reverseLinkedList(linkedList.head);
//		System.out.println("Reverse Linked List is: ");
//		linkedList.printLinkedList();
//		linkedList.reverseLinkedListV1(linkedList.head);
//		System.out.println("Reverse Linked List is: ");
//		linkedList.printLinkedList(linkedList.head);
//////		System.out.println("Middle node is "+linkedList.middleNode(linkedList.head));
////		LoopDetection ld=new LoopDetection();
////		System.out.println(ld.traceLoop(linkedList.head));
//		linkedList.reverseLinkedListV2(linkedList.head);
//		linkedList.printLinkedList(linkedList.head);




	}

}
