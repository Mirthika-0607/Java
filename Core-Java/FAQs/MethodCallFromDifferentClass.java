package com.test;

public class MethodCallFromDifferentClass {
	public static void main(String argv[]) {
		System.out.println("Main method of current class");
		MethodCall.m1();
		MethodCall.main(null);
		DifferentClass.m2();
		System.out.println("Main method of current class");
	}
}
class DifferentClass{
	public static void m2() {
		System.out.println("m2 started");
		System.out.println("m2 ended");
	}
}
