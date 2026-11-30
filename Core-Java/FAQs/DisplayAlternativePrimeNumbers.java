package com.test;
import java.util.Scanner;
public class DisplayAlternativePrimeNumbers {
	public static void main(String[] argv) {
		Scanner sc = new Scanner(System.in);
		int l = sc.nextInt();
		int u = sc.nextInt();
		int count = 0;
		int alt = 0;
		for(int i=l;i<=u;i++) {
			if(i<=1) continue;
			boolean f = true;
			for(int j=2;j<=i/2;j++) {
				if(i%j==0) {
					f = false;
					break;
				}
			}
			if(f && alt%2==0) {
				System.out.println(i);
				alt++;
			}
			else if(f) alt++;
		}
	}
}
