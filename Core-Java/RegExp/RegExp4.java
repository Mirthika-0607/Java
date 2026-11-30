package com.RegExp;

import java.util.regex.Pattern;
import java.util.regex.Matcher;
public class RegExp4 {
	public static void main(String[] args) {
		String string = "abc";
		String expString = ".";
		Pattern p = Pattern.compile(expString);
		Matcher matcher = p.matcher(string);
		System.out.println(matcher.find());
		System.out.println(matcher.find());
		System.out.println(matcher.find());
		System.out.println(matcher.find());
//		while(matcher.find()) {
//			System.out.println(matcher.group());
//		}
	}
}
