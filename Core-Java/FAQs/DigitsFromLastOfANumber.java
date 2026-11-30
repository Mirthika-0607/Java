package com.test;
import java.util.Scanner;
public class DigitsFromLastOfANumber {
	public static void main(String[] argv) {
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		while(num!=0) {
			System.out.println(num%10);
			num/=10;
		}
	}
}
