package com.test;

public class ChangeConsecutiveLetters {
	public static void main(String[] argv) {
		String s = "Boaa";
		char[] ch = s.toCharArray();
		for(int i=1;i<ch.length;i++) {
			if(ch[i]==ch[i-1])
				ch[i] = '$';
		}
		System.out.println(ch);
	}
}
