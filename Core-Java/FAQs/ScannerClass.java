package com.test;
import java.util.Scanner;
public class ScannerClass {
	public static void main(String[] argv) {
		Scanner sc = new Scanner(System.in);
		byte b = sc.nextByte();
		short s = sc.nextShort();
		int i = sc.nextInt();
		long l = sc.nextLong();
		float f = sc.nextFloat();
		double d = sc.nextDouble();
		char c = sc.next().charAt(0);
		boolean bool = sc.nextBoolean();
		String str_oneword = sc.next();
		String str_morewords = sc.nextLine();
		System.out.println(b);
		System.out.println(s);
		System.out.println(i);
		System.out.println(l);
		System.out.println(f);
		System.out.println(d);
		System.out.println(c);
		System.out.println(bool);
		System.out.println(str_oneword);
		System.out.println(str_morewords);
		
	}

}
