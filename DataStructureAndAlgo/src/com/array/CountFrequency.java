package com.array;

//You are given an array 'arr' of length 'n' containing integers within the range '1' to 'x'.
//
//
//
//Your task is to count the frequency of all elements from 1 to n.
//
//Note:
//You do not need to print anything. Return a frequency array as an array in the function 
//such that index 0 represents the frequency of 1, index 1 represents the frequency of 2, and so on.
//Example:
//Input: �n� = 6 �x� = 9 �arr� = [1, 3, 1, 9, 2, 7]    
//Output: [2, 1, 1, 0, 0, 0]

public class CountFrequency {

	public static void main(String[] args) {
		int n=6,x=9;
		int[] a={1, 3, 1, 9, 2, 7};
		int[] res =countFrequency(n,x,a);
		for(int val:res)
			System.out.print(val+" ");
		 
	}

	private static int[] countFrequency(int n, int x, int[] a) {
		System.out.println(n);
		int[] hash=new int[x];
		int[] res=new int[n];
		for(int i=0;i<n;i++)
		{
			hash[a[i]-1]+=1;
		}
		if(x>n){
		for(int i=0;i<n;i++)
			res[i]=hash[i];
		}
		else{
			for(int i=0;i<x;i++)
				res[i]=hash[i];
		}
		return res;
	}

}
