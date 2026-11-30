package com.test;

public class MaximumOccurrence {
	public static void main(String[] argv) {
		String s1 = "aabbccc";
		int mcount = Integer.MIN_VALUE;
		String mchar = "";
		while(s1.length()>0) {
			char ch = s1.charAt(0);
			String s2 = s1.replace(ch+"", "");
			int count = s1.length()-s2.length();
			if(mcount == count) {
				mchar += " "+ch;
			}
			else if(mcount < count) {
				mcount = count;
				mchar = ch+"";
			}
			s1 = s2;
		}
		System.out.println(mchar +"="+mcount);
	}
}
