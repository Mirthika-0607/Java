package com.string;

import java.util.Scanner;

public class SpiralMartix {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int m = sc.nextInt();
		int[][] mtx = new int[n][m];
		int l = 0;
		int r = m - 1;
		int t = 0;
		int b = n - 1;
		int val = 0;
		sc.close();
		while (l <= r && t <= b) {
			for (int i = l; i <= r; i++) {
				mtx[t][i] = fib(val++);
			}
			t++;
			for (int i = t; i <= b; i++) {
				mtx[i][r] = fib(val++);
			}
			r--;
			if (t <= b) {
				for (int i = r; i >= l; i--) {
					mtx[b][i] = fib(val++);

				}
				b--;
			}
			if (l <= r) {
				for (int i = b; i >= t; i--) {
					mtx[i][l] = fib(val++);
				}
				l++;
			}

		}

		for (int i = 0; i < n; i++) {
			for (int j = 0; j < m; j++) {
				System.out.print(mtx[i][j] + "\t");
			}
			System.out.println();
		}
	}
	public static int fib(int n) {
		if (n == 1 || n == 0)
			return n;
		return fib(n - 2) + fib(n - 1);
	}
}
