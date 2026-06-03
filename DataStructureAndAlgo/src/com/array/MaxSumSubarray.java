package com.array;

public class MaxSumSubarray {

	public static void main(String[] args) {
		int[] a= {1,0,1,2,1,1,7,5};
		int k=3;
		System.out.println(maxSubArray(a,k));
	}

	private static int maxSubArray(int[] a, int k) {
		int maxSum=0;
		for(int i=0;i<a.length-k+1;i++) {
			int sum=0;
			for(int j=0;j<k;j++) {
				sum+= a[j+i];
			}
			maxSum=Integer.max(maxSum, sum);
		}
		return maxSum;
		
	}

}
