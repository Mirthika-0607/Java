package com.string;

public class SumOfNumAndSepStrings {
	public static void main(String[] args) {
		String string = "I 873 an 89393 a software 8393923";
		String[] str = string.split(" ");
		int sum = 0;
		String sepString = "";
		for(int i=0;i<str.length;i++) {
			if(Character.isDigit(str[i].charAt(0))) {
				sum += Integer.parseInt(str[i]);
				continue;
			}
			
			if(!sepString.isEmpty()) sepString +=" "+ str[i];
			else sepString += str[i];
		}
		System.out.println(sum);
		System.out.println(sepString);
	}
}
