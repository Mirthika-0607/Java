package com.recursion;

public class ArmStrongNumberUsingRecursion {
	public static void main(String[] argv) {
		int n = 154;
		int num = createNumber(n,(n+"").length());
		if(n==num) {
			System.out.println("ArmStrong number");
			return;
		}
		System.out.println("Not ArmStrong number");
	}
	public static int createNumber(int n,int l) {
		int sum = (int) Math.pow(n%10, l);
		if(n<=9) return sum;
		return sum+createNumber(n/10,l);
	}
}
