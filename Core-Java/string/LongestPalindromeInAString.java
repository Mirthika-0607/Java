package com.string;


public class LongestPalindromeInAString{
	public static void main(String[] args) {
		String s = "malayalam";
		String mch = "";
		for(int i=0;i<s.length();i++) {
			for(int j=i+1;j<s.length();j++) {
				String str = s.substring(i,j+1);
				if(isPalindrome(str,i,str.length()-1) && mch.length() < str.length())
					mch = str;
			}
		}
		System.out.println(mch);
	}
	public static boolean isPalindrome(String s,int f,int l) {
		if(f>=l) return true;
		if(s.charAt(f) != s.charAt(l)) return false;
		return isPalindrome(s, f+1, l-1);
	}
}
