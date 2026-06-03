package com.basic;

public class PrimeFactors extends isPrime {

	public static void main(String[] args) {
		printPrimeFactorsV1(450);
		
	}
	//Naive Method
	private static void printPrimeFactors(int n) {
		for(int i=2;i<n;i++)
		{
			if(isPrimeV1(i))
			{
				int x=i;
				while(n%x==0){
					System.out.println(i);
					x=x*i;
				}
			}
		}
	}
	
	//Efficient Method
	private static void printPrimeFactorsV1(int n){
		if(n==1)
			System.out.println("Not valid!");
		for(int i=2;i<=Math.sqrt(n);i++)
		{
			if(isPrimeV1(i))
			{
				while(n%i==0){
					System.out.println(i);
					n=n/i;
				}
			}
		}
		if(n>3)
			System.out.println(n);
	}
}
