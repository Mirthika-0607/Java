package com.string;

import java.util.Scanner;

public class NumbersToStrings {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int num = scanner.nextInt();
		pw(num / 10000000, " Crore");
		pw((num / 100000) % 100, " Lakh");
		pw((num / 1000) % 100, " Thousand");
		pw((num / 100) % 10, " Hundred");
		pw(num % 100, "");
		scanner.close();
	}

	public static void pw(int num, String s) {
		String[] string1 = { "", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine", "Ten",
				"Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen" };
		String[] string2 = { "","", "twenty", "thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety" };
		if (num == 0) {
			return;
		}

		if (num < 20) {
			System.out.print(string1[num] +" "+ s + " ");
		} else {
			System.out.print(string2[num / 10] + " ");

			if (num % 10 != 0) {
				System.out.print(string1[num % 10] + " ");
			}

			System.out.print(s + " ");
		}
	}
}
