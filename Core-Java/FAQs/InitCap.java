package com.test;

public class InitCap {
	public static void main(String[] argv) {
		String s = "   java is Easy";
		char[] ch = s.toCharArray();
		for(int i=0;i<ch.length;i++) {
			if((ch[i]!=' ' && ch[i]>='a' && ch[i]<='z') && (i==0 || ch[i-1]==' ')) {
					ch[i] -= 32;
			}
		}
		System.out.println(ch);
	}
}
