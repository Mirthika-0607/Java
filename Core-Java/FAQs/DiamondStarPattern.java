package com.test;

public class DiamondStarPattern {
	public static void main(String[] argv) {
		int n = 5;
		for (int i = 1; i <= n; i++) {
			for (int j = i; j < n; j++) {
				System.out.print("  ");
			}

			for (int j = 1; j <= (2 * i - 1); j++) {
				System.out.print("* ");
			}

			System.out.println();
		}
		for (int i = n - 1; i >= 1; i--) {

			for (int j = i; j < n; j++) {
				System.out.print("  ");
			}
			for (int j = 1; j <= (2 * i - 1); j++) {
				System.out.print("* ");
			}

			System.out.println();
		}
	}
}