package com.Arrays;

import java.util.Arrays;
import java.util.HashSet;

public class ThreeSum {
	public static void main(String[] args) {
		int[] arr = {1, 4, 45, 6, 10, 8};
		int t = 22;
		System.out.println(Arrays.toString(method1(arr,t)));
		System.out.println(Arrays.toString(method2(arr,t)));
	}
	public static int[] method1(int[] arr, int t) {
		for (int i = 0; i < arr.length; i++) {
			for (int j = i+1; j < arr.length; j++) {
				for (int k = j+1;  k < arr.length; k++) {
					if(arr[i]+arr[j]+arr[k] == t)
						return new int[] {arr[i], arr[j], arr[k]};
				} 
			}
		}
		return null;
	}
	
	public static int[] method2(int[] arr, int t) {
		
		for(int i = 0;i<arr.length-2;i++) {
			HashSet<Integer> map = new HashSet<>();
			for(int j = i+1 ; j<arr.length;j++) {
				int rem = t - (arr[i] + arr[j]);
				if(map.contains(rem))
					return new int[] {arr[i], arr[j], rem};
				map.add(arr[j]);
			}
		}
		return null;
	}
}
