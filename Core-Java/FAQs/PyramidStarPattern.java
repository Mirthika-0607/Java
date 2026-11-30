package com.test;

public class PyramidStarPattern {
	public static void main(String[] argv) {
		int n=5;
		for(int i=1;i<=n;i++) {
			for(int j=i;j<n;j++) {
				System.out.print("  ");
			}
			for(int j=1;j<=i*2-1;j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}
}
