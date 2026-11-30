package com.test;
import java.util.Scanner;
public class CharDiamondPattern {
	public static void main(String[] argv) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int sp = n/2;
		int st = 1;
		char ch = 65;
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=sp;j++) {
				System.out.print(" ");
			}
			for(int j=1;j<=st;j++) {
				if(j==1||j==st)
					System.out.print(ch);
				else
					System.out.print(" ");
			}
			System.out.println();
			if(i <= n/2) {sp--;st+=2; ch++;}
			else {sp++;st-=2;ch--;}
		}
		
	}
}
