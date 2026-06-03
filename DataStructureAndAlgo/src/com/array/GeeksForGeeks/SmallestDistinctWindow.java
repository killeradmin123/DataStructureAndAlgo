package com.array.GeeksForGeeks;

import java.util.HashMap;
import java.util.HashSet;

public class SmallestDistinctWindow {
    public static void main(String[] args) {
        String s="ADOBECODEBANC";
        System.out.println(findSubString(s));
        //findSubString(s);
    }

    private static int findSubString(String s) {
        HashSet<Character> set=new HashSet<>();
        for(char ch:s.toCharArray())
            set.add(ch);
        System.out.println(set);
        int ans=s.length();
        int i=0,j=0;
        HashMap<Character,Integer> map=new HashMap<>();
        //GEEKSGEEKSFOR--> {G:2,E:4,K:2,S:2,F:1,O:1,R:1}
        while(i<s.length()){
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
            System.out.println(map);
            if(map.size()==set.size()){
                System.out.println("match found");
                while(map.get(s.charAt(j))>1){
                    map.put(s.charAt(j),map.getOrDefault(s.charAt(j),0)-1);
                    System.out.println(map);
                    j++;
                }
                ans=Math.min(ans,i-j+1);
            }
            i++;
        }
        return ans;
    }
}
