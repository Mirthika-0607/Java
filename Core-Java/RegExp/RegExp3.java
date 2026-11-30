package com.RegExp;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
public class RegExp3 {
	public static void main(String[] args) {
		
//		Quantifiers
		String string = "ababaabbacaac";
//		String expString = "ab{2}"; 
//		String expString = "a{2}b{2}"; 
//		String expString = "ab{0,}";
		String expString = "ab{1,2}"; 
		Pattern pattern = Pattern.compile(expString);
		Matcher matcher = pattern.matcher(string);
		while(matcher.find())
			System.out.println(matcher.group());
	}

}
