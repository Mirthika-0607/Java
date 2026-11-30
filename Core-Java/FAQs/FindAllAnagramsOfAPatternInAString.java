package com.test;
import java.util.*;
public class FindAllAnagramsOfAPatternInAString {
	public static void main(String[] argv) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Anagram String: ");
		String str = sc.nextLine().toLowerCase().replace(" ", "");
		System.out.println("Enter the Pattern: ");
		String pattern = sc.nextLine().toLowerCase().replace(" ", "");
		ArrayList<Integer> result = new ArrayList<>();
		HashMap<Character,Integer> patternMap = new HashMap<>();
		for(int i=0;i<pattern.length();i++) {
			char ch = pattern.charAt(i);
			if(patternMap.containsKey(ch)) {
				patternMap.put(ch, patternMap.get(ch)+1);
			}
			else {
				patternMap.put(ch, 1);
			}
		}
		for(int i=0;i<=str.length()-pattern.length();i++) {
			HashMap<Character,Integer> strMap = new HashMap<>();
			for(int j=i;j<pattern.length()+i;j++) {
				char ch = str.charAt(j);
				if(strMap.containsKey(ch)) {
					strMap.put(ch, strMap.get(ch)+1);
				}
				else {
					strMap.put(ch, 1);
				}
			}
			if(patternMap.equals(strMap)) {
				result.add(i);
			}
		}
		System.out.println(result);
		sc.close();
	}
}
