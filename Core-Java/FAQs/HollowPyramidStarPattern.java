package com.test;

public class HollowPyramidStarPattern {
	public static void main(String[] argv) {
		int n=5;
		for(int i=1;i<=n;i++) {
			for(int j=i;j<n;j++) {
				System.out.print("  ");
			}
			for(int j=1;j<=i*2-1;j++) {
				if(j==1 || j==i*2-1 || i==n) {
					System.out.print("* ");
				}
				else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
	}
}
