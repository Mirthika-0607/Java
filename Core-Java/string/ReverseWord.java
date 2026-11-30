package com.string;

public class ReverseWord {
	public static void main(String[] args) {
		String string = "java is easy";
		String[] str = string.split(" ");
		for(int i=str.length-1;i>=0;i--)
			System.out.print(str[i]+ " ");
	}
}
