package com.test;

public class DuplicationToNumber {
	public static void main(String[] argv) {
		String s = "Mirthika Balamurugan";
		char[] ch = s.toCharArray();
		for(int i=0;i<ch.length;i++) {
			if(ch[i]>='0' && ch[i]<='9') continue;
			char count = '1';
			for(int j = i+1;j<ch.length;j++) {
				if(ch[i]==ch[j]) {
					count++;
					ch[j] = count;
				}
			}
			if(count != '1') ch[i] = '1';
		}
		System.out.println(ch);
	}
}
