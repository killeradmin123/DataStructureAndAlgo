package com.basic;

import java.util.Scanner;

public class ComputePower {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter two number: ");
		int n=sc.nextInt();
		int pow=sc.nextInt();
		System.out.println(computePow(n,pow));
		sc.close();
	}
	
	//Naive solution
	//Time complexity theta(n)
	private static int computePow(int n,int pow)
	{
		int res=1;
		for(int i=0;i<pow;i++)
		{
			res*=n;
		}
		return res;
	}
	//Using recursion
	private static int computePower(int n, int pow) {
		if(pow==0)
			return 1;
		if(pow==1)
			return n;
		return 2*computePower(n,pow-1);
	}

}
