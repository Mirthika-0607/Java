package com.TwoDArrays;

import java.util.Scanner;

public class SpiralPattern {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int n = scanner.nextInt();
		int arr[][] = new int[n][n];
		char dir = 'r';
		int row = 0;
		int col = -1;
		for(int i=1;i<=n*n;i++) {
			switch (dir) {
			case 'r':
				arr[row][++col] = i;
				if(col == n-1 || arr[row][col+1] != 0)
					dir = 'd';
				break;
			case 'd':
				arr[++row][col] = i;
				if(row == n-1 || arr[row+1][col] != 0)
					dir = 'l';
				break;
			case 'l':
				arr[row][--col] = i;
				if(col == 0 || arr[row][col-1] != 0)
					dir = 'u';
				break;
			case 'u':
				arr[--row][col] = i;
				if(row == 0 || arr[row-1][col] != 0)
					dir = 'r';
				break;
			}
		}
		for(int[] ar : arr) {
			for(int num : ar)
				System.out.print(num+"\t");
			System.out.println();
		}
		scanner.close();
	}
}
