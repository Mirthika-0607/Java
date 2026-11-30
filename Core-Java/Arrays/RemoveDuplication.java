package com.Arrays;

import java.util.ArrayList;

public class RemoveDuplication {
	public static void main(String[] args) {
		int[] arr = {2,3,2,4,3,4};
		method1(arr);
		method2(arr);
	}
	public static void method1(int[] arr) {
		ArrayList<Integer> al = new ArrayList<>();
		for(int i=0;i<arr.length;i++) {
			if(!al.contains(arr[i])) {
				al.add(arr[i]);
			}
		}
		System.out.println(al);
	}
	public static void method2(int[] arr) {
		for(int i=0;i<arr.length;i++) {
			boolean flag = true;
			for(int j=0;j<i;j++) {
				if(arr[j]==arr[i]) {
					flag = false;
					break;
				}
			}
			if(flag) System.out.print(arr[i]+" ");
		}
	}
}
