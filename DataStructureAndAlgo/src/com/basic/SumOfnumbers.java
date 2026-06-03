package com.basic;

import java.util.Scanner;


public class SumOfnumbers {
	//Using for loop
	private static int sum(int n) {
		int result=0;
		for(int i=1;i<=n;i++)
		{
			result+=i;
		}
		return result;
	}
	//using Mathematics Formula
	private static int sumV1(int n){
		return n*(n+1)/2;
	}
	//Using recurtion
	private static int sumV2(int n){
		if(n<=0)
			return 0;
		return n+sumV2(n-1);
	}

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter the number: ");
		int n=sc.nextInt();
		//System.out.println(sum(n));
		//System.out.println(sumV1(n));
		System.out.println(sumV2(n));
	}

}
