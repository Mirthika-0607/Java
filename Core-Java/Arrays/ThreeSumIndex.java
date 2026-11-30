package com.Arrays;

import java.util.Arrays;
import java.util.HashMap;

public class ThreeSumIndex {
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
						return new int[] {i, j, k};
				} 
			}
		}
		return null;
	}
	
	public static int[] method2(int[] arr, int t) {
		
		for(int i = 0;i<arr.length-2;i++) {
			HashMap<Integer,Integer> map = new HashMap<>();
			for(int j = i+1 ; j<arr.length;j++) {
				int rem = t - (arr[i] + arr[j]);
				if(map.containsKey(rem))
					return new int[] {i, j, map.get(rem)};
				map.put(arr[j],j);
			}
		}
		return null;
	}
}
