package com.Arrays;

public class BinarySearch {
	public static void main(String[] args) {
		int[] arr = {2,4,6,8,10};
		int key = 2;
		System.out.println(search1(arr,key));
		System.out.println(search2(arr,key,0,arr.length-1));
	}
	public static int search1(int[] a,int k) {
		int st = 0;
		int end = a.length-1;
		while(st<=end) {
			int mid = (st+end)/2;
			if(a[mid]== k) return mid;
			else if(a[mid]<k) st = mid+1;
			else end = mid-1;
		}
		return -1;
	}
	public static int search2(int[] a,int k,int s,int e) {
		if(s>e) return -1;
		int mid = (s+e)/2;
		if(a[mid] == k) return mid;
		else if(a[mid] <k) return search2(a,k,mid+1,e);
		else return search2(a,k,s,mid-1);
	}
}
