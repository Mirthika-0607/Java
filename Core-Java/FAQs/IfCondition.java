package com.test;
import java.util.Scanner;
public class IfCondition {
	public static void main(String argv[]) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter your age: ");
		int a = sc.nextInt();
		if(a<50) {
			System.out.print("Age is less than 50");
		}
	}
}
