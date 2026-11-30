package com.test;

public class Swapping {
	public static void main(String[] argv) {
		int a =10, b=20;
		System.out.println("Before Swapping : ");
		System.out.println("a : "+a);
		System.out.println("b : "+b);
		int c = b;
		b = a;
		a = c;
		System.out.println("After Swapping : ");
		System.out.println("a : "+a);
		System.out.println("b : "+b);
	}
}
