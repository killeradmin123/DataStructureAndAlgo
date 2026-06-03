package com.array;

public class LargestElement {
	public static void main(String[] args) {
		int a[]={20,80,100,67,35,102};
		System.out.println("MAX Value contains in this array is: "+largestElement(a));
	}
	private static int largestElement(int[] a) {
		if(a.length==1)
			return a[0];
		if(a.length==2)
			return Math.max(a[0], a[1]);
		
		int start=1,end=a.length-2;
		int max=0;
		max=(a[0]>=a[a.length-1])?a[1]:a[a.length-1];
		while(start<=end)
		{
			if(a[start]>=a[end] && a[start]>=max){
				max=a[start];
			}
			else if(a[start]<a[end] && a[end]>=max)
			{
				max=a[end];
			}
			start++;end--;
		}
		return max;
	}
}