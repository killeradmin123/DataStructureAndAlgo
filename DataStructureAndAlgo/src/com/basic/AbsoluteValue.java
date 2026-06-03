package com.basic;

import java.util.Scanner;

public class AbsoluteValue {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number: ");
		int n=sc.nextInt();
		System.out.println(absolute(n));
		sc.close();
	}

	private static int absolute(int n) {
		if(n>=0)
			return n;
		else
			return n-n-n;
		
	}

}
