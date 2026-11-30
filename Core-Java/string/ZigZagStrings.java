package com.string;

public class ZigZagStrings {
	public static void main(String[] args) {
		String s = "MirthikaBalamurugan";
		int n = 3;
		if(n==1) {
			System.out.println(s);
			return;
		}
		StringBuilder[] rows = new StringBuilder[n];
		for(int j=0;j<n;j++) {
			rows[j] = new StringBuilder();
		}
		int i=0;
		int row = 0;
		boolean top = true;
		while(i < s.length()) {
			rows[row].append(s.charAt(i));
			i++;
			if(row==0) {
				row++;
				top = false;
			}
			else if(row == n-1) {
				row--;
				top = true;
			}
			else if(top)
				row--;
			else {
				row++;
			}
		}
		for(int j=0;j<n;j++) {
			System.out.print(rows[j]);
		}
		
	}
}
