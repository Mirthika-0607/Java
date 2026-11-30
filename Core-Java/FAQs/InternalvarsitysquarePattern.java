package com.test;

public class InternalvarsitysquarePattern {
	public static void main(String[] argv) {
		int n= 3;
		printer(-1,n);
		for(int i=1;i<n;i++) {
			printer(i,n);
		}
		printer(-1,n);
	}
	public static void printer(int val, int n) {
		for(int j=0;j<n;j++) {
			if(val != -1 && j == n/2) {
				System.out.print(val);
			}
			else {
				System.out.print(n);
			}
		}
		System.out.println();
	}
}
