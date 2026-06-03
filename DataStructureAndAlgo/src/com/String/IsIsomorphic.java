package com.String;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

//https://leetcode.com/problems/isomorphic-strings/
public class IsIsomorphic {
    public static void main(String[] args) {
        String s="paper";
        String t="title";
        System.out.println(islomorphic(s,t));
    }

    //using s_ and t_ just to differentiate key and to save from hash collision
    private static boolean islomorphic(String s, String t) {
        if(s.length()!=t.length()) return false;
        Map<String,Integer> map= new HashMap<>();
        for(int i=0;i<s.length();i++){
            if(!Objects.equals(
                    map.put("s_"+s.charAt(i),i),
                    map.put("t_"+t.charAt(i),i)
            )) return false;
        }
        return true;
    }
}
