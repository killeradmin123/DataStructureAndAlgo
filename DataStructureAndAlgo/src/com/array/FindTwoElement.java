package com.array;

import java.util.Arrays;

public class FindTwoElement {

	public static void main(String[] args) {
		int[] a={13,33,43,16,25,19,23,31,29,35,10,2,32,11,47,15,34,46,30,26,41,18,5,17,37,39,6,4,20,27,9,3,8,40,24,44,14,36,7,38,12,1,42,12,28,22,45};
		for(int x:findTwoElementV1(a,a.length))
			System.out.print(x+" ");
	}
	//Method 1, space complexity:O(n) time complexity O(2n)
	static int[] findTwoElement(int[] a,int n){
		int[] res=new int[2];
		int[] arr=new int[n+1];
		Arrays.fill(arr, 0);
		for(int i=0;i<a.length;i++)
		{
			arr[a[i]]+=1;
		}
		for(int x:arr)
			System.out.print(x+" ");
		System.out.println();
		for(int i=1;i<arr.length;i++)
		{
			if(arr[i]>1)
				res[0]=i;
			if(arr[i]==0)
				res[1]=i;
		}
		return res;
	}
	
	//Method 2
	//time complexity is O(n) and space complexity is O(1)
	
	static int[] findTwoElementV1(int[] a,int n){
		{
			int res[]=new int[2];
			long Sn=(n*(n+1))/2;
			long S2n=(n*(n+1)*(2*n+1))/6;
			long S=0,S2=0;
			for(int i=0;i<a.length;i++){
				S+=a[i];
				S2+=(long)a[i] * (long)a[i];
			}
			
			long val1=S-Sn;
			long val2=S2-S2n;
			
			val2=val2/val1;
			long x = (val1 + val2)/2;
			long y = (val2 - x);
			
			res[0]=(int) x;
			res[1]=(int) y;
			return res;
		}
	}

}
