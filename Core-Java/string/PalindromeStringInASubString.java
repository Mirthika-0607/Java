package com.string;

public class PalindromeStringInASubString{
	public static void main(String[] args) {
		String s = "malayalam";
		for(int i=0;i<s.length();i++) {
			for(int j=i+3;j<s.length();j++) {
				String str = s.substring(i,j);
				if(isPalindrome(str,0,str.length()-1))
				System.out.println(str);
			}
		}
	}
	public static boolean isPalindrome(String s,int f,int l) {
		if(f>=l) return true;
		if(s.charAt(f) != s.charAt(l)) return false;
		return isPalindrome(s, f+1, l-1);
	}
}
