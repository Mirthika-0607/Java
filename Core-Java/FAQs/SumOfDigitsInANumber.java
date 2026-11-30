package com.test;
import java.util.Scanner;
public class SumOfDigitsInANumber {
	public static void main(String[] argv) {
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		int sum=0;
		while(num>0) {
			sum+=num%10;
			num/=10;
		}
		System.out.println(sum);
	}
}
