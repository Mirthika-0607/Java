package com.test;

public class TriangleStarPattern {
	public static void main(String[] argv) {
		int n = 5;
		for(int i=0;i<n;i++) {
			for(int j=i;j>=0;j--) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}
}
