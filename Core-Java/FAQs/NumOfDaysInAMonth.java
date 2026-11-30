package com.test;
import java.util.Scanner;
public class NumOfDaysInAMonth {
	public static void main(String[] argv) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Month: ");
		int m = sc.nextInt();
		System.out.println("Enter Year: ");
		int yr = sc.nextInt();
		switch(m) {
		case 1:
		case 3:
		case 5:
		case 7:
		case 8:
		case 10:
		case 12:
			System.out.println("31 Days");
			break;
		case 4:
		case 6:
		case 9:
		case 11:
			System.out.println("30 Days");
			break;
		case 2:
			if(yr%400==0 || (yr%4==0 && yr%100!=0)) {
				System.out.println("29 Days");
			}
			else {
				System.out.println("28 Days");
			}
			break;
		default:
			System.out.println("Enetr correct Month Number");
		}
	}
}
