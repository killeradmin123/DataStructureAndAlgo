package com.basic;

import java.util.Scanner;

public class Palindrome {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter any digit: ");
		int n=sc.nextInt();
		if(palindrome(n))
			System.out.println("The given no "+n+" is a palindrome number.");
		else
			System.out.println("The given no "+n+" is not a palindrome number.");
		sc.close();
	}
	private static boolean palindrome(int n) {
		int rev=0;
		int temp=n;
		while(n>0)
		{
			rev=rev*10+(n%10);
			n/=10;
		}
		return(rev==temp);
		
	}
	private static boolean palindromeV1(int n) {
		String rev="";
		int number=n;
		while(n>0)
		{
			rev+=n%10;
			n=n/10;
		}
		return(number==Integer.parseInt(rev));
		
	}

}
