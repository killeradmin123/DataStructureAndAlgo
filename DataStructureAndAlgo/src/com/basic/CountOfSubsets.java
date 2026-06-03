package com.basic;

public class CountOfSubsets {
	public static void main(String[] args) {
		int a[]={6,2,4,2};
		int n=4;
		int sum=8;
		System.out.println(countOfSubsets(a,n,sum));
	}
	private static int countOfSubsets(int[] a, int n, int sum) {
		if(n==0)
			return (sum==0)? 1:0;
		return countOfSubsets(a,n-1,sum)+ countOfSubsets(a,n-1,sum-a[n-1]);
	}
}
