package com.String;

import java.util.Arrays;

public class SortVowels {
    public static void main(String[] args) {
        String s = "lEetcOde";
        System.out.println(sortVowels(s));
        //expected -> "lEOtcede"
    }

    private static String sortVowels(String s) {
        int vowelCount = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (isVowel(ch)) {
                vowelCount++;
            }
        }

        char[] vowels = new char[vowelCount];
        int fill = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (isVowel(ch)) {
                vowels[fill++] = ch;
            }
        }

        Arrays.sort(vowels);

        StringBuilder sb = new StringBuilder();
        int index = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (isVowel(ch)) {
                sb.append(vowels[index++]);
            } else {
                sb.append(ch);
            }
        }
        return String.valueOf(sb);
    }

    static boolean isVowel(char ch) {
        return "aeiouAEIOU".indexOf(ch) != -1;
    }
}
