package com.test;

public class VariablesAndTypes {
	int i = 1; // non static variable
	static int j = 2; // static variable
	public static void main(String[] argv) {
		int k =3;    // local variable
		System.out.println(k);
		VariablesAndTypes.m1();
		System.out.println(k);
	}
	public static void m1() {
		int k=4;
		System.out.println(k);
	}

}
