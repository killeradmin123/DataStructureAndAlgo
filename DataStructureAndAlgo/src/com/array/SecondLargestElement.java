package com.array;

public class SecondLargestElement {

	public static void main(String[] args) {
		int[] a={1,2,3,4};
		System.out.println(secondLargestElement(a));
	}

	private static int secondLargestElement(int[] a) {
		if(a.length==2)
			return Math.min(a[0], a[a.length - 1]);
		
		int start=1,end=a.length-2;
		int max=0,secondLargest=0;
		max=(a[0]>=a[a.length-1])?a[1]:a[a.length-1];
		while(start<=end)
		{
			if(a[start]>=a[end] && a[start]>=max){
				secondLargest=max;
				max=a[start];
			}
			else if(a[start]<a[end] && a[end]>=max)
			{
				secondLargest=max;
				max=a[end];
			}
			start++;end--;
		}
		return secondLargest;
	}
}
