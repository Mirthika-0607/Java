package com.test;

public class DuplicationCharInString {
	public static void main(String[] argv) {
		String s = "javadev";
		String rs = "";
		char[] ch = s.toCharArray();
		for(int i=0;i<ch.length;i++) {
			if(ch[i]=='\u0000') continue;
			int count = 1;
			for(int j=i+1;j<ch.length;j++) {
				if(ch[i]==ch[j]) {
					count++;
					ch[j] = '\u0000';
				}
			}
			if(count != 1)
				rs += ch[i];
		}
		System.out.println(rs);
	}
}
