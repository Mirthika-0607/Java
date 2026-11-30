package com.test;

public class ChangeVowels {
	public static void main(String[] argv) {
		String s = "javadevaa";
		int count = count(s);
		if(count < 3) {
			System.out.println(s);
			return;
		}
		System.out.println(changes(s));
	}
	public static char[] changes(String s) {
		char[] ch = s.toCharArray();
		for(int i=0;i<s.length();i++) {
			char c = s.charAt(i);
			if(c == 'a'||c == 'e'||c == 'i'||c == 'o'||c == 'u')
				ch[i] = '_';
		}
		
		return ch;
	}
	public static int count(String s) {
		int count = 0;
		for(int i=0;i<s.length();i++) {
			char ch = s.charAt(i);
			if(ch == 'a'||ch == 'e'||ch == 'i'||ch == 'o'||ch == 'u')
				count++;
		}
		return count;	
	}
}
