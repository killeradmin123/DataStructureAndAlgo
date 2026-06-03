package com.array.leetcode;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {

	public static void main(String[] args) {
		int[] a ={3,3};
		int target=6;
		int[] res =twoSum(a,target);
		for(int x:res)
			System.out.print(x+" ");
	}

	private static int[] twoSum(int[] a, int target) {
		Map<Integer,Integer> map=new HashMap<>();
		for(int i=0;i<a.length;i++){
			int x=target-a[i];
			if(map.containsKey(x))
				return new int[]{map.get(x),i};
			map.put(a[i],i);
		}
		
		return new int[]{};
	}

}
