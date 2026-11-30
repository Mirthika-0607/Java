package com.string;


public class PermutationString {
	public static void main(String[] args) {
		String s = "abc";
		isPermutation(s,0,s.length()-1);
	}
	public static void isPermutation(String str,int s,int e) {
		if(s==e) {
			System.out.println(str);
			return;
		}
		for(int i=s;i<=e;i++) {
			String s1 = swap(str,s,i);
			isPermutation(s1, s+1, e);
		}
	}
	public static String swap(String s,int i, int j) {
		char[] ch = s.toCharArray();
		char temp = ch[i];
		ch[i] = ch[j];
		ch[j] = temp;
		return new String(ch);
	}
}
