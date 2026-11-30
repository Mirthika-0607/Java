package com.Arrays;

import java.util.Arrays;

public class Move0sToRightSide {
	public static void main(String[] args) {
		int[] a = {1,0,2,0,3,0};
		method1(a);
		method2(a);
		method3(a);
		
	}
	public static void method1(int[] a) {
		int[] b = new int[a.length];
		int j = 0;
		for(int i=0;i<a.length;i++) {
			if(a[i]!=0)
				b[j++] = a[i];
		}
		System.out.println(Arrays.toString(b));
	}
	public static void method2(int[] a) {
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a.length-i-1;j++) {
				if(a[j]==0) {
					a[j] = a[j]+a[j+1];
					a[j+1] = a[j]-a[j+1];
					a[j] = a[j] - a[j+1];
				}	
			}
		}
		System.out.println(Arrays.toString(a));
	}
	public static void method3(int[] a) {
		int index = 0;
		for(int i=0;i<a.length;i++) {
			if(a[i] !=0) {
				a[index] = a[i];
				index++;
			}
		}
		while(index<a.length) {
			a[index] = 0;
			index++;
		}
		System.out.println(Arrays.toString(a));
	}
}
