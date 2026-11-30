package com.Arrays;

public class LongestCommonPrefix {
	public static void main(String[] args) {
		String[]  strs = {"flower","flow","flight"};
		System.out.println(longestCommonPrefix(strs));
	}
    public static String longestCommonPrefix(String[] strs) {
        int ms = Integer.MAX_VALUE;
        for(int i=0;i<strs.length;i++){
            if(strs[i].length() < ms)
            ms = strs[i].length();
        }
        int i=0;
        while(ms>i){
            char ch = strs[0].charAt(i);
            for(int j=1;j<strs.length;j++){
                if(strs[j].charAt(i)!=ch){
                	return strs[0].substring(0,i);
                }
            }
            i++;
        }
        return strs[0].substring(0,i);
    }
}

