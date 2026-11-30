package com.test;
import java.util.Scanner;
public class PatternProblem4 {
	public static void main(String[] argv) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		for(int i=0;i<=n*2-1;i++) {
			if(i==n) continue;
			for(int j=0;j<=n*2-1;j++) {
				if(j==n) continue;
				int num = Math.min(Math.min(i, j), Math.min(n*2-i-1, n*2-j-1));
				System.out.print(n-num);
			}
			System.out.println();
		}	
	}
}
