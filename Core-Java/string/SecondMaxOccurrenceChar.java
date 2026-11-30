package com.string;

public class SecondMaxOccurrenceChar {
	public static void main(String[] argv) {
		String string = "abbccc";
		char fch = '\u0000';
		char sch = '\u0000';
		int fmc = 0;
		int smc = 0;
		char[] ch = string.toCharArray();
		for(int i=0;i<string.length();i++) {
			if(ch[i]=='\u0000') continue;
			int count = 1;
			for(int j = i+1;j<ch.length;j++) {
				if(ch[i]==ch[j]) {
					count++;
					ch[j] = '\u0000';
				}
			}
			if(fmc < count) {
				smc = fmc;
				sch = fch;
				fmc = count;
				fch = ch[i];
			}
			else if (smc < count) {
				smc = count;
				sch = ch[i];
			}
			
		}
		System.out.println("Second max count " +smc);
		System.out.println("Second max char " +sch);
	}
}
