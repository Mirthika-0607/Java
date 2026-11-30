package com.test;

public class ConditionalOperators {
	public static void main(String[] argv) {
		int a=20,b=30,c=50;
		int d = (a>b)? (a>c)?a:c : (b>c)?b:c;
		int e = (a<b)? (a<c)?a:c : (b<c)?b:c;
		System.out.println("Greatest of a 3 number: "+ d);
		System.out.println("Smallest of a 3 number: "+ e);
	}

}
