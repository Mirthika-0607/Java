package com.test;

import java.util.ArrayList;
import java.util.HashMap;

public class GroupAnagrams {
	public static void main(String[] argv) {
		String[] arr = {"eat","tea","tan","ate","nat","bat"};
		HashMap<HashMap<Character,Integer>,ArrayList<String>> map = new HashMap<>();
		ArrayList<ArrayList<String>> result = new ArrayList<>();
		for(int i=0;i<arr.length;i++) {
			HashMap<Character,Integer> checkarr = createArray(arr[i]);
			if(map.containsKey(checkarr)) {
				map.get(checkarr).add(arr[i]);
			}
			else {
				map.put(checkarr, new ArrayList<>());
				map.get(checkarr).add(arr[i]);
			}
		}
		for(ArrayList<String> group : map.values()) {
			result.add(group);
		}
		System.out.print(result);
	}
	public static HashMap<Character,Integer>  createArray(String str){
		HashMap<Character,Integer> map = new HashMap<>();
		for(int i=0;i<str.length();i++) {
			char ch = str.charAt(i);
			if (map.containsKey(ch)) {
				map.put(ch,map.get(ch) + 1);
			}
			else {
				map.put(ch, 1);
			}
		}
		return map;
	}

}
