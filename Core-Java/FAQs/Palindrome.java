package com.test;

public class Palindrome {
	public static void main(String[] argv) {
		String s1 = "madam";
		String s2 = "sir";
		System.out.println(check1(s1));
		System.out.println(check1(s1));
		System.out.println(check2(s2));
		System.out.println(check2(s2));
		
	}
	public static String check1(String s) {
		String rev = "";
		for(int i = s.length()-1;i>=0;i--) {
			rev += s.charAt(i);
		}
		return rev.equals(s)?"Palinderome":"NotPalindrome";
	}
	public static Boolean check2(String s) {
		int i = 0;
		int j = s.length()-1;
		while(i<j) {
			if(s.charAt(i) != s.charAt(j)) return false;
			i++;
			j--;
		}
		return true;
	}
}
