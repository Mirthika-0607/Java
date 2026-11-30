package com.recursion;

public class PerfectNumberUsingRecursion {
	public static void main(String[] argv) {
		int n = 6;
		System.out.println(n == isPerfect(n,n/2+1));
	}
	public static int isPerfect(int n,int d) {
		if(d==1) return 1;
		if(n%d==0)  return d+isPerfect(n,d-1);
		else return isPerfect(n,d-1);
	}
}
