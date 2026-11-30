package com.Arrays;

public class MaxProfitInAWeek {
	public static void main(String[] args) {
		int[] arr = {7,1,5,3,7,4};
		int profit = 0;
		for(int i = 0;i<arr.length;i++) {
			for (int j = i+1; j < arr.length; j++) {
				if(arr[j] - arr[i]>profit)
					profit = arr[j] - arr[i];
			}
		}
		System.out.println(profit);
	}
}
