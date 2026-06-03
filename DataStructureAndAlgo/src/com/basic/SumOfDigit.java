package com.basic;

public class SumOfDigit {

	public static void main(String[] args) {
		int n=1234;
		System.out.println(sumOfDigit(n));

	}

	private static int sumOfDigit(int n) {
		if(n==0)
			return 0;
		return n%10 + sumOfDigit(n/10);
	}

}
