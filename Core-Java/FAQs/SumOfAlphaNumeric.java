package com.test;

public class SumOfAlphaNumeric {
	public static void main(String[] argv) {
		String s = "@123ABCabc))";
		int sum = 0;
		for(int i=0;i<s.length();i++) {
			char ch = s.charAt(i);
			if(ch >= '0' && ch <= '9') sum += ch - '0';
		}
		System.out.println("sum: " + sum);
	}
}
