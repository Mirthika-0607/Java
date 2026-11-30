package com.RegExp;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
public class RegEmp2 {
	public static void main(String[] args) {
//		String string = "ab0AabA2babbb3b";
//		String expString = "[ab]";
//		String expString = "[ab][ba]";
//		String expString = "[a-z][0-9][a-z]";
//		String expString = "[A-Z][0-9][a-z]";
		
		
//		String string = "A123%dd1!2a23sa!!";
//		String expString = "[^a-z][0-9]";
		
//		First letter Special Letter
//		Second Number
//		Third Alphabet
//		String expString = "[^a-z A-Z 0-9][0-9][a-z A-Z]";
//		Pattern pattern = Pattern.compile(expString);
		
//		To access the Dot for the String
//		String string = "A123%dd1!2.23sa.!";
//		String expString = "[.]";
//		Pattern pattern = Pattern.compile(expString);
		
//		Group and Back References
//		String string = "abababbacaac";
//		String expString = "([a-z])([a-z])\\1"; // First group char and last char should be same
		
//		String string = "abababbacaac";
//		String expString = "([a-z])([a-z])\\2"; // second group char and last char should be same

		
		String string = "abababbacaac";
		String expString = "([a-z][a-z])\\1"; // first group char and last char should be same

		Pattern pattern = Pattern.compile(expString);
		Matcher matcher = pattern.matcher(string);
		while(matcher.find())
			System.out.println(matcher.group());
	}

}
