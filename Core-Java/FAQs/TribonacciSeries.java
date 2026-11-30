package com.test;
import java.util.Scanner;
public class TribonacciSeries {
	public static void main(String[] argv) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		method1(n);
		method2(n);
	}
	public static void method1(int n) {
		int a=0,b=1,c=1,d;
		while(a<=n) {
			System.out.println(a);
			d = a+b+c;
			a = b;
			b = c;
			c = d;
		}
	}
	public static void method2(int n) {
		int a = -1,b=1,c=a+b,d=a+b+c;
		while(d<=n) {
			System.out.println(d);
			a = b;
			b = c;
			c = d;
			d = a+b+c;
		}
	}
}
