package com.test;

public class UniqueChar {
	public static void main(String[] argv) {
		String s = "java";
		char[] ch = s.toCharArray();
		for(int i=0;i<ch.length;i++) {
			if(ch[i]=='\u0000') continue;
			boolean f = true;
			for(int j = i+1;j<ch.length;j++) {
				if(ch[i]==ch[j]) {
					f = false;
					ch[j] = '\u0000';
				}
			}
			if(f) System.out.println(ch[i]);
		}
		
	}
}
