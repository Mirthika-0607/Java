package com.recursion;

public class StrongNumberUsingRecursion {

		public static void main(String[] argv) {
			int n = 145;
			System.out.println(n == isStrong(n));
		}
		public static int isStrong(int n) {
			if(n==0) return 0;
			return fact(n%10)+ isStrong(n/10);
		}
		public static int fact(int n) {
			if(n==1 || n==0) return 1;
			return n*fact(n-1);
		}

}

