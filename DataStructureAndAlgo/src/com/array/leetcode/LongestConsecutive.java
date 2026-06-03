package com.array.leetcode;

import java.util.Arrays;
import java.util.HashSet;

//https://leetcode.com/problems/longest-consecutive-sequence/
public class LongestConsecutive {
    public static void main(String[] args) {
        int[] a={100,4,200,1,3,2};

        int x=longestConsecutive(a);
        int y=longestConsecutiveV1(a);
        System.out.println("Longest consecutive :"+x);
        System.out.println("Longest consecutive :"+y);
    }

    private static int longestConsecutiveV1(int[] a) {
        if(a.length == 0)
            return 0;
        Arrays.sort(a);
        int longest=1;
        int streak=1;
        for(int i=1;i<a.length;i++){
            if(a[i]==a[i-1]){
                continue;
            } else if (a[i] == a[i-1]+1) {
                streak++;
            } else{
                longest = Math.max(longest,streak);
                streak=1;
            }
        }
        return Math.max(longest,streak);
    }

    private static int longestConsecutive(int[] a) {
        if(a.length == 0)
            return 0;

        int longest=0;
        HashSet<Integer> set=new HashSet<>();

        for(int x:a)
            set.add(x);

        for(int num:set){
            if(!set.contains(num-1)){
                int current=num;
                int streak=1;

                while(set.contains(current+1)){
                    current++;
                    streak++;
                }
                longest = Math.max(longest,streak);
            }
        }
        return longest;
    }
}
