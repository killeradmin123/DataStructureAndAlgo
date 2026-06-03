package com.array.GeeksForGeeks;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class MaxUniqueSubstring {
    public static void main(String[] args) {
        String s="abcabcbb";
        System.out.println(lengthOfLongestSubstring(s));
        System.out.println(lengthOfLongestSubstringV1(s));
    }

    private static int lengthOfLongestSubstring(String s) {
        if(s.isEmpty())
            return 0;
        int l=0,r=0;
        HashMap<Character,Integer> map=new HashMap<>();
        int maxLen=0;
        while (r < s.length()) {
            char rightChar = s.charAt(r);
            map.put(rightChar, map.getOrDefault(rightChar, 0) + 1);

            // If duplicate character found, shrink the window
            while (map.get(rightChar) > 1) {
                char leftChar = s.charAt(l);
                map.put(leftChar, map.get(leftChar) - 1);
                if (map.get(leftChar) == 0) {
                    map.remove(leftChar);
                }
                l++;
            }
            // Update max length of substring
            maxLen = Math.max(maxLen, r - l + 1);
            r++;
        }

        return maxLen;
    }

    public static  int lengthOfLongestSubstringV1(String str){
        int left=0,max=0;

        Set<Character> set=new HashSet<>();
        for(int right=0;right<str.length();right++){
            char c =str.charAt(right);
            while(set.contains(c)){
                set.remove(str.charAt(right));
                left++;
            }
            set.add(c);
            max=Math.max(max,right-left+1);
        }
        return max;
    }
}
