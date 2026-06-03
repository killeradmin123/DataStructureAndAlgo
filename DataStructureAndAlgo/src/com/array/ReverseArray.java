package com.array;

public class ReverseArray {

	public static void main(String[] args) {
		int a[]={10,34,50,7,90,36};
		for(int x:a)
			System.out.print(x+" ");
		System.out.println();
		int res[]=reverseArray(a);
		for(int x:res)
			System.out.print(x+" ");
	}

	private static int[] reverseArray(int[] a) {
		int start=0,end=a.length-1;
		while(start<end)
		{
			int temp=a[start];
			a[start]=a[end];
			a[end]=temp;
			start++;end--;
		}
		return a;		
	}
}
