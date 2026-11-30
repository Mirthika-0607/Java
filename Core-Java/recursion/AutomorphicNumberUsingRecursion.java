package com.recursion;

public class AutomorphicNumberUsingRecursion {
	public static void main(String[] argv) {
		int n = 5;
		System.out.println(isAutomorphic(n,(int)Math.pow(n,2)));
	}
	public static boolean isAutomorphic(int num,int pow) {
		if(num == 0) return true;
		if(num%10 != pow%10) return false;
		return isAutomorphic(num/10,pow/10);
	}
}
