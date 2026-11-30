package com.test;
import java.util.Scanner;
public class IndexOfChar {
	public static void main(String[] argv) {
		Scanner sc = new Scanner(System.in);
		String s = sc.next();
		char ch = sc.next().charAt(0);
		System.out.println(index(s,ch));
	}
	public static int index(String s, char ch) {
		for(int i=0;i<s.length();i++) {
			if(s.charAt(i)==ch) {
				return i;
			}
		}
		return -1;
	}
}
