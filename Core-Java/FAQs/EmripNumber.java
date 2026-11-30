package com.test;
import java.util.Scanner;
public class EmripNumber {
	public static void main(String[] argv) {
		Scanner sc = new Scanner (System.in);
		int num = sc.nextInt();
		int n = num;
		int count = 0;
		while(n>0) {
			count++;
			n/=10;
		}
		int pow = 1;
		for(int i=1;i<count;i++) {
			pow*=10;
		}
		n = num;
		int rev = 0;
		while(n>0) {
			rev += n%10*pow;
			pow/=10;
			n/=10;
		}
		if(num<=1||rev<=1) {
			System.out.println("Not a Emrip Number");
			return;
		}
		int i = 1;
		if(num != rev) {
			while(i==1 || i==2) {
				int check;
				if(i==1) check = num;
				else check = rev;
				boolean f = true;
				for(int j=2;j<=check/2;j++) {
					if(check%j==0) {
						f = false;
						break;
					}
				}
				if(!f) break;
				i++;
			}
		}
		if(i==3) System.out.println("Emrip Number");
		else System.out.println("Not a Emrip Number");
	}
}
