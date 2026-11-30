package com.test;
import java.util.Scanner;
public class PrimeNumbers {
	public static void main(String[] argv) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int num = sc.nextInt();
		int i;
		for(i=2;i<num/2;i++) {
			if(num%i==0) {
				break;
			}
		}
		if(i==num/2+1 && num>=2) {
			System.out.println(num + " is prime number");
		}
		else {
			System.out.println(num + " is not a prime number");
		}
	}
}
