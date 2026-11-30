package com.recursion;

import java.util.Scanner;

public class ReverseNumber {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int n = scanner.nextInt();
		ReverseANumber( n);
	}

	public static void ReverseANumber(int n) {
		if(n==0) return;
		System.out.println(n);
		ReverseANumber(n-1);
	}
	
}
