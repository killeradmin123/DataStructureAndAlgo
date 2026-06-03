package com.basic;

public class GenerateSubsets {

	public static void main(String[] args) {
		String s="AB";
		generatesSubsets(s,"",0);
	}

	private static void generatesSubsets(String s,String cur,int i) {
		if(s.length()==i)
		{
			System.out.println(cur);
			return;
		}
		generatesSubsets(s,cur,i+1);
		generatesSubsets(s, cur + s.charAt(i), i+1);
	}
}
