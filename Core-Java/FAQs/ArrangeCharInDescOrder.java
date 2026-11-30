package com.test;

public class ArrangeCharInDescOrder {
	public static void main(String[] argv) {
		String s = "javadev";
		char[] ch = s.toCharArray();
		for(int i=0;i<ch.length;i++) {
			for(int j=i;j<ch.length-1;j++) {
				if(ch[j]<ch[j+1]) {
					char temp = ch[j];
					ch[j] = ch[j+1];
					ch[j+1] = temp;
				}
			}
		}
		System.out.println(ch);
	}

}
