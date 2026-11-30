package com.test;

public class LogicalOr {
	public static void main(String[] argv) {
		int a = 10;
		int b = 20;
		System.out.println(a<b||b!=a);
		System.out.println((a<b||b>a)||(a==b||b!=a));
		System.out.println((a>b||b<a)&&(a!=b||b>a));
		System.out.println((a>b&&b<a)||(a!=b&&b>a));
		System.out.println((a>=b&&b<=a)||(a!=b&&b>a));
	}
}
