package com.SlidingWindow;
//https://leetcode.com/problems/find-all-anagrams-in-a-string/?envType=problem-list-v2&envId=sliding-window
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

public class FindAllAnagrams {
    public static void main(String[] args) {
        String s="cbaebabacd";
        String p="abc";
        List<Integer> res= anagram(s,p);
        res.forEach(System.out::println);
    }
    private static ArrayList<Integer> anagram(String s, String p) {
        ArrayList<Integer> result = new ArrayList<>();
        if (s.length() < p.length()) return result;

        int[] charCount = new int[26];

        // Pre-fill charCount with p's character frequencies
        for (char c : p.toCharArray()) {
            charCount[c - 'a']++;
        }

        int start = 0, end = 0;
        int count = p.length(); // number of characters still needed to match

        while (end < s.length()) {
            // Expand window: if this char is needed (count > 0 in charCount), reduce count
            if (charCount[s.charAt(end) - 'a'] > 0) {
                count--;
            }
            charCount[s.charAt(end) - 'a']--;
            end++;

            // All characters matched → valid anagram window found
            if (count == 0) {
                result.add(start);
            }

            // Window has reached p.length(), shrink from left
            if (end - start == p.length()) {
                if (charCount[s.charAt(start) - 'a'] >= 0) {
                    count++; // we're removing a needed character
                }
                charCount[s.charAt(start) - 'a']++;
                start++;
            }
        }
        return result;
    }
}
