package com.test;
import java.util.*;
import java.lang.*;
public class CompareAnagramStrings {

	public static void main(String[] argv) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter 2 string to check Anagram");
		String str1 = sc.nextLine().toLowerCase().replace(" ", "");
		String str2 = sc.nextLine().toLowerCase().replace(" ", "");
		if(str1.length() == str2.length()) {
			int[] checkArr = new int[26];
			for(int i=0;i<str1.length();i++) {
				checkArr[str1.charAt(i)-'a']++;
				checkArr[str2.charAt(i)-'a']--;
			}
			for(int i=0;i<checkArr.length;i++) {
				if(checkArr[i] != 0) {
					System.out.println("Not a Anagram macha!!!");
					return;
				}
			}
			System.out.println("Wow String is anagram macha!!");
			return;
		}
		System.out.println("Not a Anagram macha!!!");
		return;
	}
}
