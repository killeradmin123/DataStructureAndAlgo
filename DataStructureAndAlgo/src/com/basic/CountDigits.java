package com.basic;

import java.util.Scanner;

public class CountDigits {
	private static int countDigits(int n){
		int count=0;
		while(n>0)
		{
			n = n/10;
			count+=1;
		}
		return count;
	}

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter any digit: ");
		int n=sc.nextInt();
		System.out.println(countDigits(n));

	}

}
