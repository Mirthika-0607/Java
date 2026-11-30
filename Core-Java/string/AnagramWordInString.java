package com.string;
public class AnagramWordInString {
	public static void main(String[] args) {
		String s = "Be Silent listen Silent what iam saying".toLowerCase();
		String[] str = s.split(" ");
//		for(int i=0;i<str.length;i++) {
//			if(isAnagram(str[i],str,i))
//				System.out.println(str[i]);
//		}
		for(int i=0;i<str.length;i++) {
			for (int j = i+1; j < str.length; j++) {
				if(checkAnagram(str[i], str[j]))
					System.out.println(str[i]);
			}
		}
	}
//	public static boolean isAnagram(String s,String[] str, int i ) {
//		for(int j=0;j<str.length;j++) {
//			if(j==i) continue;
//			if(checkAnagram(s,str[j])) {
//				return true;
//			}
//		}
//		return false;
//	}
	public static boolean checkAnagram(String s1, String s2) {
		if(s1.length()!=s2.length()) return false;
		if(s1.length() == 0 && s2.length() ==0) return true;
		char ch = s1.charAt(0);
		s1 = s1.replace(ch+"", "");
		s2 = s2.replace(ch+"", "");
		return checkAnagram(s1,s2);
	}
}
