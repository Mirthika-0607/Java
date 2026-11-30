package com.test;
import java.util.Scanner;
public class ReverseANumber {
	public static void main(String[] argv) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int num = n;
		int count = 0;
		while(n>0) {
			count++;
			n/=10;
		}
		n = num;
		int rev = 0;
		int pow = 1;
		for(int i=1;i<count;i++) {
			pow*=10;
		}
		while(n>0) {
			rev += n%10*pow;
			pow/=10;
			n/=10;
		}
		System.out.println(rev);
	}
}
