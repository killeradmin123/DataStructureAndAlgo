package com.array.GeeksForGeeks;

import java.util.HashMap;

public class LongestKSubstr {
    public static void main(String[] args) {
        String s="aabacbebebe";
        int k=5;
        System.out.println(longestkSubstr(s,k));
    }

    private static int longestkSubstr(String s, int k) {
        if(s.isEmpty())
            return 0;
        int l=0,r=0;
        int maxLen=0;
        HashMap<Character,Integer> map=new HashMap<>();

        while(r<s.length()){
            char rightChar = s.charAt(r);
            map.put(rightChar, map.getOrDefault(rightChar, 0) + 1);
            while(map.size()>k){
                char leftChar = s.charAt(l);
                map.put(leftChar, map.get(leftChar) - 1);
                if (map.get(leftChar) == 0) {
                    map.remove(leftChar);
                }
                l++;
            }
            if(map.size() == k)
                maxLen=Math.max(maxLen,r-l+1);
            r++;
        }
        return (maxLen != 0)?maxLen:-1;
    }
}
