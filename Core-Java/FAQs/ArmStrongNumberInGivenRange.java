package com.test;
import java.util.Scanner;
public class ArmStrongNumberInGivenRange {
	public static void main(String[] argv) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int l = sc.nextInt();
		int u = sc.nextInt();
		for(int i=l;i<=u;i++) {
			int prod = i*i;
			int n=i;
			while(n>0) {
				if(prod%10 != n%10) {
					break;
				}
				n/=10;
				prod/=10;
			}
			if(n==0) System.out.println(i);
		}
	}
}

