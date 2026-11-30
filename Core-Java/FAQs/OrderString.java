package com.test;

public class OrderString {
	public static void main(String[] argv) {
		String s = "@123ABCabc))";
		String uc = "", lc = "", nc = "", sp = "";
		for(int i=0;i<s.length();i++) {
			char ch = s.charAt(i);
			if(ch >= '0' && ch <= '9') nc += ch;
			else if(ch >= 'a' && ch <= 'z') lc+= ch;
			else if(ch >= 'A' && ch <= 'Z') uc+= ch;
			else sp+= ch;
		}
		System.out.println("Upper case:" + uc);
		System.out.println("Lower case:" + lc);
		System.out.println("Number:" + nc);
		System.out.println("Special char:" + sp);
		System.out.println("Ordered String:" + uc+lc+nc+sp);
	}
}
