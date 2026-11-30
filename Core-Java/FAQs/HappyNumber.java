package com.test;
import java.util.Scanner;
public class HappyNumber {
	public static void main(String[] argv) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int num =0;
		while (n>9) {
			while(n>0) {
				num += (n%10 * n%10);
				n/=10;
			}
			n = num;
			num =0;
		}
		if(n==1) System.out.println("Happy Number");
		else System.out.println("Not Happy Number");
	}
}
