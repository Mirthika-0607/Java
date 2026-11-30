package com.This;
class test{
	test() {
		this(10);
		System.out.println("test()");
	}
	test(int i){
		this(10,20);
		System.out.println("test(int)");
	}
	test(int i,int j){
		System.out.println("test(int, int)");
	}
}
public class CallToThis {
	public static void main(String[] args) {
		test t = new test();
	}
}
