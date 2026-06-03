package com.basic;

public class DigitsInFactorial extends FactorialOfNumber{

	public static void main(String[] args) {
		long n=5;
		System.out.println(digitsInFactorial(n));
	}

	private static int digitsInFactorial(long n) {
		if(n==0)
			return 1;
		double count=0;
		for(int i=2;i<=n;i++)
		{
			count =count+Math.log10(i);
		}
		
		return (int)((Math.floor(count)+1));
	}

}
