package com.string;

public class ReverseVowels {
	public static void main(String[] args) {
		String s = "Balamurugan";
		char[] ch = s.toCharArray();
		int i=0;
		int j=s.length()-1;
		String v = "aeiouAEIOU";
		while (i<j) {
			if(v.contains(ch[i]+"") && v.contains(ch[j]+"")) {
				char temp = ch[i];
				ch[i] = ch[j];
				ch[j] = temp;
				i++; 
				j--;
			}
			else if(v.contains(ch[i]+""))
				j--;
			else if(v.contains(ch[j]+""))
				i++;
			else {
				i++;
				j--;
			}
		}
		for (int k = 0; k < ch.length; k++) {
			System.out.print(ch[k]);
		}
	}
}
