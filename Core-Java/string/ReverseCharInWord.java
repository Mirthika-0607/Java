package com.string;

public class ReverseCharInWord {
	public static void main(String[] args) {
		String string = "java is easy";
		String[] str = string.split(" ");
		for(int i=0;i<str.length;i++)
			System.out.print(rev(str[i])+" ");
	}
	public static String rev(String s) {
		String revString = "";
		for(int i = s.length()-1;i>=0;i--) {
			revString += s.charAt(i);
		}
		return new String(revString);
	}
}
