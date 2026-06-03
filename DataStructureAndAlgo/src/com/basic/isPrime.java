package com.basic;

import java.util.Scanner;

public class isPrime {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number: ");
		int n=sc.nextInt();
		if(isPrimeV1(n))
			System.out.println("The given number is a prime number");
		else
			System.out.println("The given number is not a prime number");
		
		sc.close();
	}
	//Naive method
	public static boolean isPrime(int n) {
		if(n==1)
			return false;
		if(n==2 || n==3)
			return true;
		for(int i=4;i<n/2;i++)
		{
			if(n%i==0)
				return false;
		}
		return true;
	}
	//Efficient approach
	public static boolean isPrimeV1(int n){
		if(n==1)
			return false;
		if(n==2 || n==3)
			return true;
		if(n%2==0 || n%3==0)
			return false;
		for(int i=5;i<n/2;i=i+6)
		{
			if(n%i==0)
				return false;
		}
		return true;
	}

}
