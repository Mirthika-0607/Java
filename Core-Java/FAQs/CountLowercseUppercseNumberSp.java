package com.test;

public class CountLowercseUppercseNumberSp {
	public static void main(String[] argv) {
		String s = "@123ABCabc))";
		int uc = 0, lc = 0, nc = 0, sp = 0;
		for(int i=0;i<s.length();i++) {
			char ch = s.charAt(i);
			if(ch >= '0' && ch <= '9') nc++;
			else if(ch >= 'a' && ch <= 'z') lc++;
			else if(ch >= 'A' && ch <= 'Z') uc++;
			else sp++;
		}
		System.out.println("Upper case:" + uc);
		System.out.println("Lower case:" + lc);
		System.out.println("Number:" + nc);
		System.out.println("Special char:" + sp);
	}
}
