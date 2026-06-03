package com.basic;

public class QuadraticEquation {

	public static void main(String[] args) {
		int a=-981;
		int b=-31;
		int c=0;

		roots(a,b,c);	

	}
	public static void roots(int a,int b,int c){
		int d=(b*b)-4*a*c;
		if(d<0){
			System.out.println("imaginary roots");
		}else
			System.out.println((int)Math.floor((-b+Math.sqrt(d))/(2*a))+" "+(int)Math.floor((-b-Math.sqrt(d))/(2*a)));
	}
}
