package com.Numbers;
import java.util.Scanner;
public class GymMembership {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int mSMonth = scanner.nextInt();
		switch (mSMonth) {
		case 1:
			System.out.println(2000);
			break;
		case 2:
		case 3:
			System.out.println(5000);
			break;
		case 4:
		case 5:
		case 6:
			System.out.println(9000);
			break;
		case 9:
			System.out.println(12000);
			break;
		default:
			if(mSMonth < 0)
				System.out.println("Invalid Input");
			else {
				System.out.println("error");
			}
			break;
		}
		
	}
}
