package com.linkedlist;

import java.util.HashMap;

public class LoopDetection {
	
	//this solution using the extra space
	public boolean loopDetection(Node head) {
		HashMap<Node, Integer> map=new HashMap<Node, Integer>();
		Node temp= head;
		
		while(temp!=null) {
			if(map.containsKey(temp)) {
				return true;
			}
			else {
				map.put(temp, 1);
				temp=temp.next;
			}
			
		}
		return false;
	}
	
	//without using the extra space
	
	public boolean traceLoop(Node head) {
		Node slow=head;
		Node fast=head;
		
		while(fast!=null && fast.next !=null) {
			if(fast.next==slow) {
				return true;
			}
			else {
				fast=fast.next.next;
				slow=slow.next;
			}
		}
		return false;
	}

}
