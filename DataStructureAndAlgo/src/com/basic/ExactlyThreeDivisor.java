package com.basic;

import java.util.Arrays;

//Given a positive integer value N. 
//The task is to find how many numbers less than or equal to N have numbers of divisors exactly equal to 3.
public class ExactlyThreeDivisor {

	public static void main(String[] args) {
		int N=999999;
		int count=0;
		boolean[] isPrime=new boolean[N+1];
		Arrays.fill(isPrime,true);
		isPrime[0]=isPrime[1]=false;
		for(int i=2;i*i<=N;i++)
		{
			if(isPrime[i])
			{
				for(int j=i*i;j<=N;j=j+i)
				{
					isPrime[j]=false;
				}  
			}
			if(isPrime[i])
				count++;
		}
		System.out.println(count);
	}
}

