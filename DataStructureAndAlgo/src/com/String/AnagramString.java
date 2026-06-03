package com.String;

public class AnagramString {
    public static void main(String[] args) {
        String s="anagram";
        String t="nagaram";

        System.out.println(isAnagram(s,t));
    }

    private static boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()) return false;
        int[] charCount= new int[26];
        int start=0;
        while(start<s.length()){
            charCount[s.charAt(start)-'a']++;
            charCount[t.charAt(start)-'a']--;
            start++;
        }
        for(int x:charCount){
            if(x!=0){
                return false;
            }
        }
        return true;
    }
}
