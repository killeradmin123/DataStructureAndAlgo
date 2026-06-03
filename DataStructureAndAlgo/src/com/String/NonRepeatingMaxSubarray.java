package com.String;

import java.util.*;

public class NonRepeatingMaxSubarray {
    public static void main(String[] args) {
        String s="abcabcbb";
        System.out.println(longestSubString(s));
    }
    public static String longestSubString(String s){
        Map<Character, Integer> map = new HashMap<>();
        int left = 0;
        int maxLength = 0;
        int start = 0;
        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);

            if (map.containsKey(ch)) {
                left = Math.max(left, map.get(ch) + 1);
            }
            map.put(ch, right);

            if (right - left + 1 > maxLength) {
                maxLength = right - left + 1;
                start = left;
            }
        }
        return s.substring(start, start + maxLength);
    }
}
