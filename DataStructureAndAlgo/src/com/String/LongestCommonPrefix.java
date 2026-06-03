package com.String;

import java.util.Arrays;

//https://leetcode.com/problems/longest-common-prefix/description/
public class LongestCommonPrefix {
    public static void main(String[] args) {
        String[] str = {"flower", "flow", "flight"};
        System.out.println(longestCommonString(str));
    }

    private static String longestCommonString(String[] str) {
        if (str == null || str.length == 0) return "";

        String prefix = str[0];
        for (int i = 1; i < str.length; i++) {
            while (!str[i].startsWith(prefix)) {
                prefix = prefix.substring(0, prefix.length() - 1);
                System.out.println("updated prefix-> " + prefix + "  compare with String-> " + str[i]);
                if (prefix.isEmpty()) return "";
            }
        }
        return prefix;
    }

    //using sorting
//    👉 These two are the most different strings in lexicographical order
//    👉 If they share a prefix, everyone in between must share it too
    private static String longestCommonStringV1(String[] strs) {
        if (strs == null || strs.length == 0) return "";
        StringBuilder ans = new StringBuilder();

        Arrays.sort(strs);

        String f = strs[0];
        String l = strs[strs.length - 1];

        for (int i = 0; i < Math.min(f.length(), l.length()); i++) {
            if (f.charAt(i) != l.charAt(i)) {
                return ans.toString();
            }
            ans.append(f.charAt(i));
        }

        return ans.toString();
    }
}
