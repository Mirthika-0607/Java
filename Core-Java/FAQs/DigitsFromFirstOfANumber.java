package com.test;
import java.util.Scanner;
public class DigitsFromFirstOfANumber {
	public static void main(String[] argv) {
		Scanner sc  = new Scanner(System.in);
		int num = sc.nextInt();
		int n = num;
		int count = 0;
		while(num>0) {
			count++;
			num/=10;
		}
		count--;
		while(n>0) {
			int d = (int) (n/(Math.pow(10,count)));
			System.out.println(d);
			n%=(Math.pow(10,count));
			count--;
		}
	}
}
