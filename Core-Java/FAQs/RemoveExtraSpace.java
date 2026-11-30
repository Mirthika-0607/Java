package com.test;

public class RemoveExtraSpace {
	public static void main(String[] arg) {
		String s = "  java is       Eas      y soooo  ";
		String rs = "";
		int i=0,j=0,l=s.length();
		while(j<l) {
			while(j<l && s.charAt(j)==' ') {
				j++;
				i++;
			}
			while(j<l && s.charAt(j)!=' ') 
				j++;
			int k = j-1;
			while(k>=i) {
				rs += s.charAt(i);
				i++;
			}
			if(j<l)
				rs+=' ';
		}
		System.out.println(rs);
	}
}
