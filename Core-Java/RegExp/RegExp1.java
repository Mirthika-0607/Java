package com.RegExp;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public class RegExp1 {
	public static void main(String[] args) {
		String string = "ab0AabA2babbb3b";
		//String expString = "ab";
		//String expString = "a.";
		//String expString = "a.a";
		//String expString = "[ab]";
		//String expString = "[ab][ba]";
		//String expString = "[a-z][0-9][a-z]";
		String expString = "[A-Z][0-9][a-z]";
		
		Pattern pattern = Pattern.compile(expString);
		Matcher matcher = pattern.matcher(string);
		while(matcher.find())
			System.out.println(matcher.group());
	}

}
