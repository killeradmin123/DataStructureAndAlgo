package com.basic;

import java.util.Scanner;

public class CountFactZero {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number: ");
		int n=sc.nextInt();
		//System.out.println(countZero(n));
		System.out.println(countTrailingZero(n));
	}
	//Naive approach
	private static int countZero(int n) {
		int fact=1;
		for(int i=2;i<=n;i++)
		{
			fact=fact*i;
		}
		System.out.println(fact);
		int res=0;
		while(fact%10==0)
		{
			res++;
			fact= fact/10;
		}
		return res;
	}
	//Efficient approach
	private static int countTrailingZero(int num){
		int res=0;
		for(int i=5;i<=num;i=i*5){
			res=res+num/i;
		}
		return res;
	}

}
