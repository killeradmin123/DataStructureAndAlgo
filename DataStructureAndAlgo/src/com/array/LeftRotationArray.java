package com.array;

public class LeftRotationArray {

	public static void main(String[] args) {
		int[] a ={1,2,3,4,5,6,7};
		for(int x:a)
			System.out.print(x+" ");
		System.out.println();
		int rotate=3;
		int[] leftResult =leftRotateArrayV1(a,rotate);
		System.out.println("Left Rotated array is below");
		for(int x:leftResult)
			System.out.print(x+" ");
		int[] rightResult =leftRotateArrayV1(a,rotate);
		System.out.println();
		System.out.println("Right Rotated array is below");
		for(int x:rightResult)
			System.out.print(x+" ");
	}
	//BruteForce
	public static int[] leftRotateArrayV1(int[] a,int rotate){
		if(rotate>a.length)
			rotate=rotate%a.length;
		
		int[] temp =new int[rotate];
        System.arraycopy(a, 0, temp, 0, rotate);
		for(int j=0;j<a.length-rotate;j++)
		{
			a[j]=a[rotate+j];
		}
        if (a.length - (a.length - rotate) >= 0)
            System.arraycopy(temp, 0, a, a.length - rotate, a.length - (a.length - rotate));
		return a;
	}
	
	//optimized solution
	private static int[] leftRotateArray(int[] a,int rotate) {
		if(rotate>a.length)
			rotate-=a.length;
		reverse(a,0,rotate-1);
		reverse(a,rotate,a.length-1);
		reverse(a,0,a.length-1);
		
		return a;
	}

	private static int[] rightRotateArray(int[] a,int rotate){
		if(rotate> a.length)
			rotate-=a.length;

		reverse(a,0,rotate);
		reverse(a,rotate+1,a.length-1);
		reverse(a,0,a.length-1);
		return a;
	}
	private static void reverse(int[] a, int low, int high) {
		while(low<high){
			int temp=a[high];
			a[high]=a[low];
			a[low]=temp;
			low++;high--;
		}
	}
}
