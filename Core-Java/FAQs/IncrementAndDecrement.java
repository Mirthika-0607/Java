package com.test;

public class IncrementAndDecrement {
	public static void main(String[] argv) {
		int a=8;
		++a;
		a++;
		System.out.println(a++);
		System.out.println(++a);
		--a;
		a--;
		System.out.println(a--);
		System.out.println(--a);
		int i=6,j=8;
		System.out.println(i + j-- + i-- + i++ + --j + j--);
	}

}
