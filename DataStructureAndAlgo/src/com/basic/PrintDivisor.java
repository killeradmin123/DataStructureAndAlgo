package com.basic;

public class PrintDivisor {

	public static void main(String[] args) {
		allDivisorV1(99);
		//System.out.println(Math.sqrt(10));
	}
	//this method will not print all the divisor in sorted manner.
	private static void allDiviser(int n){
		for(int i=1;i<=Math.sqrt(n);i++)
		{
			if(n%i==0)
			{
				System.out.println(i);
				if(i!=n/i)
					System.out.println(n/i);
			}
		}
	}
	//this method will print all the divisor in sorted manner.
	private static void allDivisorV1(int n){
		int i;
		for(i=1;i*i<n;i++)
		{
			if(n%i==0)
				System.out.println(i);
		}
		for(;i>=1;i--){
			if(n%i==0)
				System.out.println(n/i);
		}
	}
}
