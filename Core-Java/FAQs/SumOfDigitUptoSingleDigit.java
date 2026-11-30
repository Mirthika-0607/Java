package com.test;
import java.util.Scanner;
public class SumOfDigitUptoSingleDigit {
	public static void main(String[] argv) {
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		while(num>9) {
			int sum=0;
			while(num>0) {
				sum+=num%10;
				num/=10;
			}
			num = sum;
		}
		System.out.println(num);
	}
}
