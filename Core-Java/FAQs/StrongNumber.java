package com.test;
import java.util.Scanner;
public class StrongNumber {
	public static void main(String[] argv) {
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		int n = num;
		int sum = 0;
		while(n>0) {
			sum += fact(n%10);
			n/=10;
		}
		if(sum == num)
			System.out.println("Strong Number");
		else
			System.out.println("Not a Strong Number");
	}
	public static int fact (int n) {
		if(n==0 || n==1) {
			return 1;
		}
		return n* fact(n-1);
	}
}
