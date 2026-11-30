package com.test;
import java.util.Scanner;
public class PatternProblem2 {
	public static void main(String[] argv) {
		Scanner sc = new Scanner(System.in);
		String str = sc.next();
		int i = 0;
		boolean f = false;
		while(i<=str.length()) {
			if(3*i-2 == str.length()) {
				f = true;
				break;
			}
			i++;
		}
		if(f) {
			int l = 0;
			for(int j = 1;j<=i;j++) {
				for(int k = 1;k<=i;k++) {
					if(j==1 || (j+k)==(i+1) || j==i) {
						System.out.print(str.charAt(l++)+" ");
					}
					else System.out.print("  ");
				}
				System.out.println();
			}
		}
		else {
			System.out.print("No");
		}
	}
}
