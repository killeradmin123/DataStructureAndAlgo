package com.array.leetcode;
//An integer array is called arithmetic if it consists of at least three elements and 
//if the difference between any two consecutive elements is the same.
//
//For example, [1,3,5,7,9], [7,7,7,7], and [3,-1,-5,-9] are arithmetic sequences.
//Given an integer array nums, return the number of arithmetic subarrays of nums.
//
//A subarray is a contiguous subsequence of the array.


public class NumberOfAirthmaticSlices {

	public static void main(String[] args) {
		int[] a={1,2,3,6,9};
		System.out.println(numberOfArithmaticSlicesV2(a));
	}
	//time complexity O(n) and space complexity O(n)

	private static int numberOfArithmaticSlices(int[] a) {
		int[] d=new int[a.length];
		int res=0;
		for(int i=2;i<a.length;i++){
			if(a[i]-a[i-1]==a[i-1]-a[i-2]){
				d[i]=1+d[i-1];
				res+=d[i];
			}
		}
		return res;
	}
	//space complexity O(1)
	private static int numberOfArithmaticSlicesV1(int[] a) {
		int count=0;
		int res=0;
		for(int i=2;i<a.length;i++){
			if(a[i]-a[i-1]==a[i-1]-a[i-2]){
				count++;
				res+=count;
			}
			else
				count=0;
		}
		return res;
	}
	//using formula
	private static int numberOfArithmaticSlicesV2(int[] a) {
		int count=0;
		int res=0;
		for(int i=2;i<a.length;i++){
			if(a[i]-a[i-1]==a[i-1]-a[i-2]){
				count++;
			}
			else{
				res=res+ (count * (count+1))/2;
				count=0;
			}
		}
		return res+(count*(count+1))/2;
	}
}
