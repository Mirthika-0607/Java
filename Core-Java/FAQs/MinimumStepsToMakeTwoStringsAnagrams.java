package com.test;
import java.util.HashMap;
import java.util.Scanner;
public class MinimumStepsToMakeTwoStringsAnagrams {
	public static void main(String[] argv) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter String1");
		String str1 = sc.nextLine().toLowerCase().replace(" ", "");
		System.out.println("Enter String1");
		String str2 = sc.nextLine().toLowerCase().replace(" ", "");
		HashMap<Character,Integer> map1 = createMap(str1);
		HashMap<Character,Integer> map2 = createMap(str2);
		
		int result = compareMaps(map1,map2);
		
		System.out.println(result);
	}
	public static HashMap<Character,Integer> createMap(String str){
		HashMap<Character,Integer> map = new HashMap<>();
		for(int i=0;i<str.length();i++) {
			char ch = str.charAt(i);
			map.put(ch, map.getOrDefault(ch,0)+1);
		}
		return map;
	}
	public static int compareMaps(HashMap<Character,Integer> map1,HashMap<Character,Integer> map2) {
		int sum = 0;
		for(char key : map1.keySet()) {
			int count1 = map1.get(key);
			int count2 = map2.getOrDefault(key, 0);
			if(count1>count2) {
				sum += (count1-count2);
			}
		}
		return sum;
	}
}
