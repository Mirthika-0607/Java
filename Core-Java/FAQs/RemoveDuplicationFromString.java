package com.test;

public class RemoveDuplicationFromString {
	public static void main(String[] argv) {
		String s = "javadev";
		String res = "";
		for(int i=0;i<s.length();i++) {
			char ch = s.charAt(i);
			if(! res.contains(ch+""))
				res += ch;
		}
		System.out.println(res);
	}
}
