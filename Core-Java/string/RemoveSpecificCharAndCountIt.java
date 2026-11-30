package com.string;

public class RemoveSpecificCharAndCountIt {
	public static void main(String[] args) {
		String s = "ab^&,.(&gf. UA6";
		String rs = ". ,";
		String res = "";
		int count = 0;
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if(!rs.contains(ch+"")) {
				count++;
				res += ch;
			}
		}
		System.out.println(res +"  "+ count);
	}
}
