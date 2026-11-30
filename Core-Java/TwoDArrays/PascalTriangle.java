package com.TwoDArrays;


public class PascalTriangle {
	public static void main(String[] args) {
		int n=5;
		int sp = n-1;
		int[][] arr = new int[n][];
		isPascal(arr);
		for(int i=0;i<arr.length;i++) {
			for (int j = 0; j < sp; j++) {
				System.out.print(" ");
			}
			for(int j=0;j<arr[i].length;j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
			sp--;
		}
		
	}
	public static void isPascal(int[][] arr) {
		for(int i=0;i<arr.length;i++) {
			arr[i] = new int[i+1];
			for(int j=0;j<arr[i].length;j++){
				if(j==0||j==i) arr[i][j] = 1;
				else arr[i][j] = arr[i-1][j-1]+arr[i-1][j];
			}
		}
	}
}
