package com.string;

public class CheckPalindromeWordInString{
	public static void main(String[] args) {
		String string = "madam sir";
		String[] str = string.split(" ");
		for(int i=0;i<str.length;i++)
			if(isPalindrome(str[i],0,str[i].length()-1))
			System.out.print(str[i]);
	}
	public static boolean isPalindrome(String s,int f,int l) {
		if(f>=l) return true;
		if(s.charAt(f)!= s.charAt(l)) return false; 
		return isPalindrome(s, f+1, l-1);
	}
}
