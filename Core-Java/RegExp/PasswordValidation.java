package com.RegExp;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PasswordValidation {
	public static void main(String[] args) {
		String string = "mirth!K@0607";
		String expString = "(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9])(?=.*[^a-zA-Z0-9]).{6,15}";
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
