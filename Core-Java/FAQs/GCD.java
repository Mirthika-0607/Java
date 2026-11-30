package com.test;
import java.util.Scanner;
public class GCD {
	public static void main(String[] argv) {
		Scanner sc = new Scanner(System.in);
		int n1 = sc.nextInt();
		int n2 = sc.nextInt();
		method1(n1,n2);
		method2(n1,n2);
	}
	public static void method1(int n1,int n2) {
		int gcd = 1;
		int con = (n1<n2)?n1:n2;
		for(int i=2;i<con/2;i++) {
			if(n1%i==0 && n2%i==0)
				gcd = i;
		}
		System.out.println(gcd);
	}
	public static void method2(int n1,int n2) {
		while(n2!=0) {
			int temp = n2;
			n2 = n1%n2;
			n1 = temp;
		}
		System.out.println(n1);
	}
}
