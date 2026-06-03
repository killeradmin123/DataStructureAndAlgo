package com.String;

import java.util.*;

/*
Given an array of strings strs, group the anagrams together. You can return the answer in any order.

Example 1:
Input: strs = ["eat","tea","tan","ate","nat","bat"]
Output: [["bat"],["nat","tan"],["ate","eat","tea"]]
Explanation:
There is no string in strs that can be rearranged to form "bat".
The strings "nat" and "tan" are anagrams as they can be rearranged to form each other.
The strings "ate", "eat", and "tea" are anagrams as they can be rearranged to form each other.
Example 2:
Input: strs = [""]
Output: [[""]]
Example 3:
Input: strs = ["a"]
Output: [["a"]]

Constraints:
1 <= strs.length <= 104
0 <= strs[i].length <= 100
strs[i] consists of lowercase English letters.
 */
public class FindAnagram {

    public static void main(String[] args) {
        String[] str = {"eat", "tea", "tan", "ate", "nat", "bat"};
        System.out.println(findGroupAnagram(str));
    }

    //using sorting+hashmap
    private static List<List<String>> findAnagrams(String[] strs) {
        Map<String,List<String>> map=new HashMap<>();
        for(String str:strs){
            char[] chars=str.toCharArray();
            Arrays.sort(chars);
            String key=new String(chars);
            map.putIfAbsent(key,new ArrayList<>());
            map.get(key).add(str);
        }
        return new ArrayList<>(map.values());
    }
    private static List<List<String>> findGroupAnagram(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        
        for(String str:strs){
            int[] count=new int[26];

            for(char ch:str.toCharArray()){
                count[ch-'a']++;
            }
            StringBuilder key=new StringBuilder();
            for(int x:count){
                key.append(x).append("#");
            }
            map.putIfAbsent(key.toString(),new ArrayList<>());
            map.get(key.toString()).add(str);
        }
        return new ArrayList<>(map.values());
    }

}
