package com.test;

public class CountNoOfWordsInAString {
	public static void main(String[] argv) {
		String s = " java is easy";
		int l = s.length();
		int count = 0;
		int i = 0;
		while(i<l) {
			
			if(s.charAt(i)!=' ' && (i==0||s.charAt(i-1)==' ')) {
				count ++;
			}
			i++;
		}
		System.out.println(count);
	}
}
