package com.test;

public class InvertedPyramidStarPattern {
	public static void main(String[] argv) {
		int n=5;
		for(int i=n;i>=1;i--) {
			for(int j=n;j>i;j--) {
				System.out.print("  ");
			}
			for(int j=i*2-1;j>=1;j--) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}
}
