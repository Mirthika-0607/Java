package com.test;
import java.util.Scanner;
public class ArmstrongNumber {
	public static void main(String[] argv) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int num = sc.nextInt();
		int temp = num;
		int count = 0;
		while(temp>0) {
			temp/=10;
			count++;
		}
		int sum = 0;
		temp = num;
		while(temp>0) {
			sum += Math.pow(temp%10, count);
			temp/=10;
		}
		if(num==sum) {
			System.out.println("The given number "+num+" is armstrong numebr");
		}
		else {
			System.out.println("The given number "+num+" is not armstrong numebr");
		}
	}
}
