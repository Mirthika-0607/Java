package com.TwoDArrays;

public class SecondMin {

	public static void main(String[] args) {
		int arr[][] = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
		int fmin = Integer.MAX_VALUE;
		int smin = Integer.MAX_VALUE;
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				if (arr[i][j] == fmin)
					continue;

				if (arr[i][j] < fmin) {
					smin = fmin;
					fmin = arr[i][j];
				} else if (arr[i][j] < smin)
					smin = arr[i][j];
			}
		}
		System.out.println(smin);
	}

}

