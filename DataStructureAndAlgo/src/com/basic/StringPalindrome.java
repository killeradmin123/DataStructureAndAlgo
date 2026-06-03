package com.basic;

public class StringPalindrome {

	public static void main(String[] args) {
		String s ="adba";
		System.out.println(palindromeCheck(s,0,s.length()-1));

	}
	private static boolean palindromeCheck(String s,int start,int end) {
		if(start>=end)
			return true;
		return (s.charAt(start)==s.charAt(end)) && palindromeCheck(s,start+1,end-1);
	}
}
