package com.Arrays;

import java.util.HashMap;

public class TwoSumIndex {
	public static void main(String[] args) {
		int[] arr = { 2, 7, 11, 15 };
		int t = 9;
		
		int[] res1 = method1(arr, t);
		for (int i : res1)
			System.out.print(i+" ");
			
		System.out.println();
		int[] res2 = method2(arr, t);
		for (int j : res2)
			System.out.print(j+" ");
			
	}
	
	public static int[] method1(int[] arr, int t) {
		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] + arr[j] == t) {
					return new int[] { i, j };				}
			}
		}
		return null;
	}

	public static int[] method2(int[] arr, int t) {
		HashMap<Integer,Integer> map = new HashMap<>();
		for (int i = 0; i < arr.length; i++) {
			int rem = t - arr[i];
			if (map.containsKey(rem)) 
				return new int[] { map.get(rem), i };
			map.put(arr[i],i);
		}
		return null;
	}


}
