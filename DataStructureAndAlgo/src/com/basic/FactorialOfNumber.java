package com.basic;

import java.util.Scanner;

public class FactorialOfNumber {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number: ");
		int n=sc.nextInt();
		//System.out.println(fact(n));
		System.out.println(fact_rec(n));
	}

	private static int fact(int n) {
		int res=1;
		for(int i=2;i<=n;i++)
		{
			res=res*i;
		}
		return res;
	}
	//using recursion
	public static int fact_rec(int n){
		return (n==0)?1:n*fact_rec(n-1);
	}
}
