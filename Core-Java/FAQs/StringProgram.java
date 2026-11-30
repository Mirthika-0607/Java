package com.test;

public class StringProgram {
	public static void main(String[] argv) {
		String str = "javadev";
		for(int i=0;i<str.length();i++) {
			System.out.println(str.charAt(i));
		}
		System.out.println("-------------");
		// reverse a string
		for(int i=str.length()-1;i>=0;i--) {
			System.out.println(str.charAt(i));
		}
		System.out.println("-------------");
		// or
		String rev = "";
		for(int i=str.length()-1;i>=0;i--) {
			rev+=str.charAt(i);
		}
		System.out.println(rev);
		System.out.println("-------------");
		// String value comparison
		String str2 = "javadev";
		System.out.println(str==str2); // false because it will compare the address of two object
		System.out.println(str.equals(str2));// true compare the values
		// find key occurrence of a given string
		System.out.println("-------------");
		char key = 'a';
		int count = 0;
		for(int i=0;i<str.length();i++) {
			if(key == str.charAt(i)) {
				count++;
			}
		}
		System.out.println(count);
		System.out.println("-------------");
		// find vowels occurrence of a given string
		int count1 = 0;
		for(int i=0;i<str.length();i++) {
			char ch = str.charAt(i);
			if('a'==ch||'e'==ch||'i'==ch||'o'==ch||'u'==ch) {
				count1++;
			}
		}
		System.out.println(count1);
		System.out.println("-------------");
		// find consonance occurrence of a given string
		int count2 = 0;
		for(int i=0;i<str.length();i++) {
			char ch = str.charAt(i);
			if('a'!=ch && 'e'!=ch &&'i'!=ch &&'o'!=ch &&'u'!=ch) {
				count2++;
			}
		}
		System.out.println(count2);
	}

}
