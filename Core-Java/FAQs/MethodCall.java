package com.test;

public class MethodCall {
	public  static void main(String[] argv) {
		System.out.println("Main function started");
		MethodCall.m1();
		System.out.println("Main function ended");
	}
	public static void m1() {
		System.out.println("m1 started");
		System.out.println("m1 ended");
	}
}
