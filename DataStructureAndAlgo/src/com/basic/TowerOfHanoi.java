package com.basic;

public class TowerOfHanoi {

	public static void main(String[] args) {
		int n=3;
		towerOfHanoi(n,'A','C','B');
	}

	private static void towerOfHanoi(int n, char source, char target, char auxiliary) {
		if(n>0)
		{
			towerOfHanoi(n-1,source,auxiliary,target);
			System.out.println("Move Disk"+n+ " from the "+source+ " to "+ target);
			towerOfHanoi(n-1,auxiliary,target,source);
		}
	}
}
