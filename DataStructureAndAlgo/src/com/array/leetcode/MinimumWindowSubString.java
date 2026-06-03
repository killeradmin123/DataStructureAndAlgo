package com.array.leetcode;

import java.util.HashMap;
import java.util.HashSet;

//Given two strings s and t of lengths m and n respectively, return the minimum window substring
//        of s such that every character in t (including duplicates) is included in the window.
//        If there is no such substring, return the empty string "".
public class MinimumWindowSubString {
    public static void main(String[] args) {
        String s="ADOBECODEBANC";
        String t="ABC";
        System.out.println(minWindow(s,t));
    }

    private static String minWindow(String s, String t) {
        String str="";
        if(s.length()<t.length())
            return "";
        int i=0,j=0;
        HashMap<Character,Integer> map=new HashMap<>();
        for(char ch:t.toCharArray()){
            map.put(t.charAt(ch),0);
        }
        System.out.println(map);
        while(i<s.length()){
            if(map.containsKey(s.charAt(i)))
                map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
            if(map.size() == t.length()){
            }
        }
        return "";
    }
}
