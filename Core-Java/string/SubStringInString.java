package com.string;

public class SubStringInString {
	public static void main(String[] args) {
		String s = "Ramana";
		System.out.println(subString(s,0,3));
		System.out.println(subString(s,3));
	}
	public static String subString(String s, int i, int j) {
		String res = "";
		for( ;i<j;i++)
			res += s.charAt(i);
		return res;
	}
	public static String subString(String s,int i) {
		String res = "";
		for( ;i<s.length();i++)
			res += s.charAt(i);
		return res;
	}
}
