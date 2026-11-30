package com.test;

public class InternalvarsitysequencesquarePattern {
	public static void main(String[] argv) {
		int n=5;
		for(int i=1;i<=n;i++) {
			System.out.print(n);
		}
		System.out.println();
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=n;j++) {
				if(j==1 || j==n) {
					System.out.print(n);
				}
				else {
					System.out.print(i);
				}
			}
			System.out.println();
		}
	}

}
