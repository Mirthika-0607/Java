package com.TwoDArrays;

public class SecondMax {

	public static void main(String[] args) {
		int arr[][] = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
		int fmax = Integer.MIN_VALUE;
		int smax = Integer.MIN_VALUE;
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				if (arr[i][j] == fmax)
					continue;

				if (arr[i][j] > fmax) {
					smax = fmax;
					fmax = arr[i][j];
				} else if (arr[i][j] > smax)
					smax = arr[i][j];
			}
		}
		System.out.println(smax);
	}

}
