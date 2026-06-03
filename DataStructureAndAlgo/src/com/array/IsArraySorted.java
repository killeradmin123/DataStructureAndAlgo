package com.array;

public class IsArraySorted {

	public static void main(String[] args) {
		int[] a ={10,12,17,45};
		if(isArraySorted(a))
			System.out.println("yes");
		else
			System.out.println("No");
	}
	//Naive Method
	private static boolean isArraySorted(int[] a) {
		for(int i=1;i<a.length;i++)
		{
			if(a[i]<a[i-1])
				return false;
		}
		return true;
	}
}
