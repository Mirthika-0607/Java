package com.test;
import java.util.*;
public class CompareAnagramStringsValidate {
	public static void main(String[] argv) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter 2 string to check Anagram");
		String str1 = sc.nextLine().toLowerCase().replace(" ", "");
		String str2 = sc.nextLine().toLowerCase().replace(" ", "");
		if(str1.length() == str2.length()) {
			System.out.println(CompareAnagramStringsValidate.checkAnagram(str1,str2));
		}
		else {
			System.out.println(false);
		}
	}
	public static boolean checkAnagram(String str1, String str2) {
		int[] checkArr = new int[26];
		for(int i=0;i<str1.length();i++) {
			checkArr[str1.charAt(i)-'a']++;
			checkArr[str2.charAt(i)-'a']--;
		}
		for(int i=0;i<checkArr.length;i++) {
			if(checkArr[i] != 0) {
				return false;
			}
		}
		return true;
	}
}
