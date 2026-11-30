package com.Numbers;
import java.util.Scanner;
public class AutomorphicNumber {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Automorpic Number:");
		int number = scanner.nextInt();
		scanner.close();
		System.out.println("Recursion "+isAutomorphicNumberUsingRec(number,number*number));
		System.out.println("AutomorphicNumber "+isAutomorphicNumber(number));
		isAutomorphicNumberUsingRecRange(1, 1000);
		isAutomorphicNumberUsingRecRange2Smallest(1, 1000);
		isAutomorphicNumberUsingRecRange2largest(1, 1000);
	}

	public static boolean isAutomorphicNumberUsingRec(int n, int pn) {
		if(n ==0 ) return true;
		if(n%10 != pn%10) return false;
		return isAutomorphicNumberUsingRec(n/10, pn/10);
	}
	
	public static boolean isAutomorphicNumber(int n) {
		int pn = n*n;
		while(n!=0) {
			if(n%10 != pn%10) {
				return false;
			}
			n/=10;
			pn/=10;
		}
		return true;
	}
	public static void isAutomorphicNumberUsingRecRange(int l, int u) {
		for(int i=l;i<=u;i++) {
			if(isAutomorphicNumberUsingRec(i,i*i))
				System.out.print(i+" ");
		}
		System.out.println();
	}
	
	public static void isAutomorphicNumberUsingRecRange2Smallest(int l, int u) {
		int count = 0;
		for(int i=l;i<=u;i++) {
			if(isAutomorphicNumberUsingRec(i,i*i)) {
				count++;
				if(count == 2) {
					System.out.println(i);
					return;
				}
			}	
		}
	}
	
	public static void isAutomorphicNumberUsingRecRange2largest(int l, int u) {
		int count = 0;
		for(int i=u;i>=l;i--) {
			if(isAutomorphicNumberUsingRec(i,i*i)) {
				count++;
				if(count == 2) {
					System.out.println(i);
					return;
				}
			}
		}
	}
}
