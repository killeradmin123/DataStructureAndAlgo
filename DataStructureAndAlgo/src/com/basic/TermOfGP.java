package com.basic;

public class TermOfGP {

	public static void main(String[] args) {
		System.out.println(termOfGP(2,3,1));

	}

	private static double termOfGP(int a, int b, int n) {
		//formula to find the nth term is A*R^N-1
		//R=B/A;
		//A*(B/A)^N-1
		return a*(Math.pow(b, n-1)/Math.pow(a, n-1));
	}
}
