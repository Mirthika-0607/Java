package com.test;

public class ObjectDeclarationAndInitialization {
	public static void main(String[] argv) {
		ObjectDeclarationAndInitialization obi;
		obi = new ObjectDeclarationAndInitialization(); // Initialization
		System.out.println(obi); // address will change
		obi = new ObjectDeclarationAndInitialization(); // ReInitialization
		System.out.println(obi); // address will change
	}
}
