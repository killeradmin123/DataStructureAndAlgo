package com.basic;

import java.util.Scanner;

public class GCD {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter two number: ");
		int a=sc.nextInt();
		int b=sc.nextInt();
	//	System.out.println(gcdV1(a,b));
	//	System.out.println(gcdV2(a,b));
		System.out.println(gcdV3(a,b));
		System.out.println(lcm(a,b));

	}

	//Naive approach
	private static int gcdV1(int a,int b) {
		int res=Math.min(a, b);
		while(res>=0){
			if(a%res==0 && b%res==0)
				break;
			res--;
		}
		return res;  
	}
	//Efficient approach version 1
	//Euclidean algorithm
	private static int gcdV2(int a,int b){
		while(a!=b){
			if(a>b)
				a=a-b;
			else
				b=b-a;
		}
		return a;
	}
	//version 2
	
	private static int gcdV3(int a,int b){
		if(b==0)
			return a;
		else 
			return gcdV3(b,a%b);
	}

	//LCM of two number
	//lcm(a,b)=a*b/gcd(a,b)
	
	private static int lcm(int a,int b){
		return a*b/gcdV3(a,b);
	}
}
