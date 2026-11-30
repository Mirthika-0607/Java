package com.test;
import java.util.Scanner;
public class PalindromeOfANumber {
	public static void main(String[] argv) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int num = n;
		int count = 0;
		while(n>0) {
			count++;
			n/=10;
		}
		int pow = 1;
		for(int i=1;i<count;i++) {
			pow*=10;
		}
		int i =0;
		n = num;
		while(i<count/2) {
			int n1 = n/pow;
			int n2 = n%10;
			if(n1!=n2) {
				break;
			}
			n%=pow;
			n/=10;
			i++;
			pow/=100;
		}
		if(i==count/2)
			System.out.println("Palindome");
		else 
			System.out.println("Not Palindrome");
	}
}
