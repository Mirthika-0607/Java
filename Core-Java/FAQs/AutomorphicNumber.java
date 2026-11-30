package com.test;
import java.util.Scanner;
public class AutomorphicNumber {
	public static void main(String[] argv) {
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		int snum = num*num;

		method1(num,snum);
		method2(num,snum);
	}
	public static void method1(int num,int snum) {
		while(num>0) {
			if(num%10 != snum%10)
				break;
			num/=10;
			snum/=10;
		}
		if(num == 0) {
			System.out.println("Automorphic Number");
		}
		else {
			System.out.println("Not a Automorphic Number");
		}
	}
	public static void method2(int num,int snum) {
		int n = num;
		int count = 0;
		while(n>0) {
			count++;
			n/=10;
		}
		if(num == snum%Math.pow(10, count))
			System.out.println("Automorphic Number");
		else
			System.out.println("Not a Automorphic Number");

	}
}
