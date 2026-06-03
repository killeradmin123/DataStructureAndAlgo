package com.array.leetcode;

import java.util.HashMap;
import java.util.Map;

public class ContainsDuplicate {

	public static void main(String[] args) {
		int[] a={1,2,3,4,6};
		System.out.println("The Array having duplicate value:"+containsDuplicate(a));
		
	}
	private static boolean containsDuplicate(int[] a) {
		Map<Integer,Integer> map=new HashMap<Integer,Integer>();
		for(int i=0;i<a.length;i++){
			if(!map.containsKey(a[i])){
				map.put(a[i],1);
			} else {
				map.put(a[i],map.get(a[i])+1);
			}
		}
		for(Map.Entry<Integer,Integer> entry:map.entrySet()){
			if(entry.getValue()>=2){
				return true;
			}
		}
		return false;
	}
}
