package com.RegExp;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MobileNumberValidation {
	public static void main(String[] args) {
		String string = "9786125211";
		String expString = "[9786][0-9]{9}";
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
