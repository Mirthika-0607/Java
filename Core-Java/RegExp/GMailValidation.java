package com.RegExp;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class GMailValidation {
	public static void main(String[] args) {
		String string = "mirthika0607@gmail.com";
		String expString = "[a-z][a-z0-9]+.{6,20}@gmail.com";
		Pattern p = Pattern.compile(expString);
		Matcher m = p.matcher(string);
		if(m.matches()) 
			// if we use find it will also compare with the substring 
			// in matcher() it will compare with the entire string 
			// for validation purpose we will always use the matches() methods 
			System.out.println("Valid Number"); 
		else
			System.out.println("Invalid Number");
	}
}
