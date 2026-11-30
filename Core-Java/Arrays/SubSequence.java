package com.Arrays;

public class SubSequence {
	public static void main(String[] args) {
		int[] arr = { 10, 9, 2, 5, 3, 7, 101, 18 };
		if (arr.length == 0)
			return;
		int maxCount = 1;
		int sIndex = 0;
		int eIndex = 0;
		int count = 1;
		int start = 0;
		for (int i = 0; i < arr.length - 1; i++) {
			if (arr[i] < arr[i + 1])
				count++;
			else {
				if (maxCount < count) {
					maxCount = count;
					sIndex = start;
					eIndex = i;
					count = 1;
					start = i+1;
				}
			}
		}
		if (maxCount < count) {
			maxCount = count;
			sIndex = start;
			eIndex = arr.length;
		}
		for (int j = sIndex; j <= eIndex; j++)
			System.out.println(arr[j]);
	}
}
