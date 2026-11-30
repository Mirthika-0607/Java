package com.test;
public class ReverseStringOnGivenString {
	public static void main(String[] argv) {
		String s = "java is easy";
		String rev = "";
		int l = s.length();
		int i = l-1;
		int j = l-1;
		while(j>=0) {
			while(j>=0 && s.charAt(j)!=' ') {
				j--;
			}
			int k = j+1;
			while(k<=i) {
				rev += s.charAt(k);
				k++;
			}
			if(j>=0)
			rev += " ";
			j--;
			i = j;
		}
		System.out.println(rev);
	}
}
