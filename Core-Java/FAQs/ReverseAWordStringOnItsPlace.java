package com.test;
import java.util.Scanner;
public class ReverseAWordStringOnItsPlace {
	public static void main(String[] argv) {
		Scanner sc = new Scanner(System.in);
		String s = "java is easy";
		int l = s.length();
		int j = 0;
		int i = 0;
		String rev = "";
		while(j<l) {
			while(j<l && s.charAt(j) !=' ')
				j++;
			int k = j - 1;
			while(k>=i) {
				rev += s.charAt(k);
				k--;
			}
			if(j<l)
			rev += " ";
			j++;
			i = j;
		}
		System.out.println(rev);
	}
}
