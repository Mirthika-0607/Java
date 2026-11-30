package com.test;

import java.util.Scanner;

public class RhombusStarPattern {
	public static void main(String[] argv) {
		System.out.println("Enter a number: ");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		for(int i=1;i<=n;i++) {
//			for(int k=i;k>0;k--) {
//				System.out.print("  ");
//			}
//			for(int j=0;j<n;j++) {
//				System.out.print("* ");
//			}
			for(int j=1;j<=n*2-1;j++) {
				if(j<i) {
					System.out.print("  ");
				}
				else if(j<i+n) {
					System.out.print("* ");
				}
			}
			System.out.println();
		}
	}

}
