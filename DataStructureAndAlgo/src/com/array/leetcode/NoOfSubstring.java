package com.array.leetcode;
//https://leetcode.com/problems/number-of-substrings-containing-all-three-characters/description/

public class NoOfSubstring {
    public static void main(String[] args) {
        String s="abcabc";
        System.out.println(noOfSubstring(s));
    }

    private static int noOfSubstring(String s) {
        int[] lastSeen={-1,-1,-1};
        int total=0;

        for(int i=0;i<s.length();i++){
            lastSeen[s.charAt(i)-'a']=i;

            if(lastSeen[0]!=-1 && lastSeen[1]!=-1 && lastSeen[2]!=-1){
                total += 1+ min(lastSeen);
            }
        }
        return total;
    }

    private static int min(int[] lastseen) {
        int num=Integer.MAX_VALUE;
        for(int val:lastseen)
            num=Math.min(num,val);
        return num;
    }
}
