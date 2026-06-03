package com.basic;

public class RopeCuttingProblem {

	public static void main(String[] args) {
		int n=5,a=1,b=3,c=2;
		System.out.println(ropeCutting(n,a,b,c));
	}

	private static int ropeCutting(int n, int a, int b, int c) {
		if(n==0)
			return 0;
		if(n<0)
			return -1;
		int res=Math.max(Math.max(ropeCutting(n-a,a,b,c),ropeCutting(n-b,a,b,c)),ropeCutting(n-c,a,b,c));
		if(res==-1)
			return -1;
		return res+1;
	}
}
