package com.test;
import java.util.Scanner;
public class AgeQuestionNestedIf {
	public static void main(String[] argv) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your age: ");
		int age = sc.nextInt();
		if(age>=26) {
			if(age<=36) {
				System.out.println("Eligible");
			}
			else {
				System.out.println("Not Eligible");
			}
		}
		else {
			System.out.println("Not Eligible");
		}
	}
}
