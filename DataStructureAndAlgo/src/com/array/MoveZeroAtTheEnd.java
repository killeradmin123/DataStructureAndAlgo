package com.array;

public class MoveZeroAtTheEnd {

	public static void main(String[] args) {
		int a[]={1,0,0,0,2,5,6,0,0};
		for(int val:a)
			System.out.print(val+" ");
		System.out.println();
		int[] res=moveZeroAtTheEnd(a);
		for(int x:res)
			System.out.print(x+" ");
	}

	private static int[] moveZeroAtTheEnd(int[] a) {
		int c=0;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]!=0){
				a[c]=a[i];
				c++;
			}
		}
		for(int k=c;k<a.length;k++)
			a[k]=0;
		return a;
	}

}
