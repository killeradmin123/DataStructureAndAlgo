package com.array.leetcode;

import java.util.HashMap;
import java.util.Map;

//https://leetcode.com/problems/single-number/description/
//Given a non-empty array of integers nums, 
//every element appears twice except for one. Find that single one.
//You must implement a solution with a linear runtime complexity 
//and use only constant extra space.

public class SingleNumber {

	public static void main(String[] args) {
		int[] a={2,2,1,1,4};
		System.out.println(singleNumberV1(a));

	}
	
	//this solution taking extra space O(n)
	private static int singleNumber(int[] a) {
		
		Map<Integer, Integer> map=new HashMap<>();
		for(int i=0;i<a.length;i++)
		{
			if(!map.containsKey(a[i]))
				map.put(a[i], 1);
			else
				map.put(a[i], map.get(a[i])+1);
		}
		for(Map.Entry<Integer, Integer> entry:map.entrySet())
		{
			if(entry.getValue()==1)
				return entry.getKey();
		}
		return -1;
	}
	//using XOR concept
private static int singleNumberV1(int[] a) {
		int result=0;
		for(int i=0;i<a.length;i++)
		{
			result^=a[i];
		}
		
		return result;
	}
//Here’s my explanation on why it works, regardless of the order of the numbers:
//Keep in mind that for any bit A, you have A^0 == A, and  A^1 != A, or 
//said differently, xor’ing with a 1 “flips” its value, and xor’ing with a 0 leaves it unchanged.
//
//Now consider each individual bit position in the int result. 
//As you traverse the array, you’ll see ints having either a 0 or 1 in that position. 
//The total number of 1s seen for that position, indicates how many times the bit at that position in result is flipped. Of course, 
//for duplicate numbers, you’ll see the same bit twice, 
//and flipping a bit twice (or any even number of times) is the same as leaving it unchanged.
//Since result starts with all the bits as 0, in the end the value for the bit at each position will be 1 iff the total number of 1s at that position is odd, 
//and that can only happen if the unique number in the array has a 1 at that bit position. 
//Therefore, all bits in result will have the same value as the bits in the unique number, so they are the same number.
}
