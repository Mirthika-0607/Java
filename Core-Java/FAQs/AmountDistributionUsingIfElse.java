package com.test;
import java.util.Scanner;
public class AmountDistributionUsingIfElse {
	public static void main(String[] argv) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the amount to transact: ");
		int amt = sc.nextInt();
		sc.close();
		if(amt>=2000) {
			System.out.println("2000 -> "+ amt/2000);
			amt %= 2000;
		}
		if(amt>=500) {
			System.out.println("500 -> "+ amt/500);
			amt %= 500;
		}
		if(amt>=200) {
			System.out.println("200 -> "+ amt/200);
			amt %= 200;
		}
		if(amt>=100) {
			System.out.println("100 -> "+ amt/100);
		}
	}
}
