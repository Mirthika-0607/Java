package com.test;

public class ReOccurrence {
	public static void main(String[] argv) {
		String s = "aabaabba";
		String k = "ab";
		int count = 0;
		for(int i=0;i<s.length()-k.length();i++) {
			int j;
			for(j = 0;j<k.length();j++) {
				if(s.charAt(i+j) != k.charAt(j)) break;
			}
			if(j== k.length()) count++;
		}
		System.out.println(count);
	}
}
