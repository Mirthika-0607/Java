package com.test;
import java.util.*;
public class Pangram {
	public static void main(String[] argv) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string: ");
		String str = sc.nextLine().toLowerCase().replace(" ","");

		int[] check = new int[26];
		for(int i=0;i<str.length();i++) {
			char ch = str.charAt(i);
			if(ch>='a' && ch<='z') {
				check[ch-'a']++;
			}
		}
		for(int val : check) {
			if(val==0) {
				System.out.println("Not a Pangram");
				sc.close();
				return;
			}
		}
		System.out.println("Pangram!!!");
		sc.close();
	}
}
