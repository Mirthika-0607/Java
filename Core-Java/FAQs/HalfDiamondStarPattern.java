package com.test;

public class HalfDiamondStarPattern {
	public static void main(String argv[]) {
		int n=5;
		for(int i=1;i<n*2;i++) {
			if(i<=n) {
				for(int j=1;j<=i;j++) {
					System.out.print("* ");
				}
			}
			else {
				for(int j=i-n;j<n;j++) {
					System.out.print("* ");
				}
			}
			System.out.println();
		}
	}
}
