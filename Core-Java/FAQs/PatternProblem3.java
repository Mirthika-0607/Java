package com.test;
import java.util.Scanner;
public class PatternProblem3 {
	public static void main(String[] argv) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		for(int i = 1;i<=n;i++) {
			for(int j=1;j<i;j++) {
				System.out.print(" ");
			}
			int val = i;
			int inc = n;
			for(int j = i;j<=n;j++) {
				System.out.print(val+" ");
				val += inc;
				inc--;
			}
			System.out.println();
		}
	}
}
