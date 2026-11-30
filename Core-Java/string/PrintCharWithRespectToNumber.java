package com.string;

public class PrintCharWithRespectToNumber {
	public static void main(String[] args) {
		String s = "ab16b5";
		String res = "";
		int j = 0;
		int l = s.length();
		char[] ch = s.toCharArray();
		while (j < l) {
			String chars = "";
			int num = 0;
			while (j < l && !(ch[j] >= '0' && ch[j] <= '9')) {
				chars += ch[j];
				j++;
			}
			while (j < l && (ch[j] >= '0' && ch[j] <= '9')) {
				num *= 10;
				num += (ch[j] - '0');
				j++;
			}
			for (int i = 0; i < num; i++)
				res += chars;
		}
		System.out.println(res);
	}
}