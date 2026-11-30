package com.Arrays;

public class IntercityAndDistance {
	public static void main(String[] args) {
		int n = 5;
		int[] ic = { 1, 2, 5 };
		int md = 0;
		for (int i = 1; i <= n; i++) {
			int min = Integer.MAX_VALUE;
			for (int j = 0; j < ic.length; j++) {
				int d = Math.abs(i - ic[j]);
				if (min > d)
					min = d;
			}
			if (min > md)
				md = min;
		}
		System.out.println(md);
	}
}
