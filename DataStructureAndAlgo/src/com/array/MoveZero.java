package com.array;

public class MoveZero {

	public static void main(String[] args) {
		int a[]={5,0,0,3,1,0,4};
		int res[]=moveZeroToRight(a);
		for(int x:res)
			System.out.print(x+" ");
	}

	private static int[] moveZeroToRight(int[] a) {
		int count=0;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]!=0)
			{
				int temp=a[i];
				a[i]=a[count];
				a[count]=temp;
				count++;
			}
		}
		return a;
	}

}
