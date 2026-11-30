package com.test;

public class ShiftOperator {
	public static void main(String[] argv) {
		int a=50;
		System.out.println(a>>2);
		System.out.println(a>>>2);
		System.out.println(a<<2);
		a=-50;
		System.out.println(a>>2);
		System.out.println(a>>>2);
		System.out.println(a<<2);
	}
}
