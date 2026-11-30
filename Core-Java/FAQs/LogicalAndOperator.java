package com.test;

public class LogicalAndOperator {
	public static void main(String[] argv) {
		int a =10;
		int b =20;
		System.out.println(a!=b && a<b);
		System.out.println((a<b & b>a) && (a<=b && b<=a));
	}
}
