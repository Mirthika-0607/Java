package com.test;

public class SquareborderPattern {
	public static void main(String[] argv) {
		int n = 3;
		int size = n*2-1;
		for(int i=0;i<size;i++) {
			for(int j=0;j<size;j++) {
				int top = i;
				int bottom = size-1-i;
				int left = j;
				int right = size-1-j;
				System.out.print(n-(Math.min(Math.min(top,bottom),Math.min(left, right))));
			}
			System.out.println();
		}
	}

}
