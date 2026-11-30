package com.test;
import java.util.*;

public class MirroredRhombusStarPattern {
	public static void main(String[] argv) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		for(int i=1;i<=n;i++) {
			for(int j=i;j<n;j++) {
				System.out.print(" ");
			}
			for(int j=n;j>=1;j--) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}
}
