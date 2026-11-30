package com.test;
import java.util.Scanner;
public class IfElseCondition {
	public static void main(String argv[]) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter your age: ");
		int a = sc.nextInt();
		if(a<50) {
			System.out.print("Age is less than 50");
		}
		else {
			System.out.print("Age is greater than 50");
		}
	}
}
