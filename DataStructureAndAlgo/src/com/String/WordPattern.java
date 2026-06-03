package com.String;
//https://leetcode.com/problems/word-pattern/description/?envType=problem-list-v2&envId=string
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class WordPattern {
    public static void main(String[] args) {
        String pattern = "abba";
        String s="dog cat cat dog";
        System.out.println(wordPatter(pattern,s));
    }

    //this logic is associated to put() returns the PREVIOUS value associated with the key
    // so, object.equals() comparing two value returns by the put method.
    // if it does not match mean there either of the key or value having another word or character.
    /*
    pattern = "ab"
    s = "dog dog"
    i=0
    put a returns null
    put dog return null
    objects.equals(null,null) -> true
    put b return null
    put dog return 0(already seen before)
    Objects.equals(null, 0) -> false
    so method will return false
     */
    private static boolean wordPatter(String pattern, String s) {
        String[] words = s.split(" ");

        if (pattern.length() != words.length) {
            return false;
        }

        Map<Object, Integer> map = new HashMap<>();

        for (int i = 0; i < words.length; i++) {
            if (!Objects.equals(
                    map.put(pattern.charAt(i), i),
                    map.put(words[i], i))) {
                return false;
            }
        }
        System.out.println(map.values());
        return true;
    }
}
