package com.basic;

import java.util.Arrays;
import java.util.Scanner;

public class Sieve {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter any number: ");
		int n=sc.nextInt();
		sieveV1(n);
		sc.close();
	}
	//Efficient approach 
	private static void sieve(int n) {
		boolean[] isPrime=new boolean[n+1];
		Arrays.fill(isPrime, true);
		for(int i=2;i*i<=n;i++){
			if(isPrime[i])
			{
				for(int j=2*i;j<=n;j=j+i)
					isPrime[j]=false;
			}
		}
		for(int i=2;i<=n;i++)
		{
			if(isPrime[i])
				System.out.print(i+" ");
		}
	}
	//More Effiecient approach
	//Time complexity=O(n*log*log(n))
	private static void sieveV1(int n)
	{
		boolean[] isPrime=new boolean[n+1];
		Arrays.fill(isPrime, true);
		for(int i=2;i<=n;i++)
		{
			if(isPrime[i])
			{
				System.out.print(i+ " ");
				for(int j=i*i;j<=n;j=j+i)
				{
					isPrime[j]=false;
				}
			}
		}
	}
}
