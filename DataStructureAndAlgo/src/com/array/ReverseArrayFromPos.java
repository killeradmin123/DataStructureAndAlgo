package com.array;

import java.util.ArrayList;
import java.util.List;

public class ReverseArrayFromPos {

	public static void main(String[] args) {
		ArrayList<Integer> array=new ArrayList<>();
		array.add(1);
		array.add(2);
		array.add(3);
		array.add(4);
		array.add(5);
		array.add(6);
		int pos=3;
		for(int a:array)
			System.out.print(a+" ");
		System.out.println();
		ArrayList<Integer> reverseArray = reverseArrayFromPos(array,pos);
		for(int x:reverseArray)
		{
			System.out.print(x+" ");
		}
	}
	private static ArrayList<Integer> reverseArrayFromPos(ArrayList<Integer> array, int pos) {
		int start=pos,end=array.size()-1;
		while(end>=start)
		{
			int temp=array.get(start);
			array.set(start, array.get(end));
			array.set(end, temp);
			start++;
			end--;
		}
		return array;	
	}

}
