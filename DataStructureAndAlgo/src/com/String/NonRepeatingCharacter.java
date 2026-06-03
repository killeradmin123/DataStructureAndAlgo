package com.String;

public class NonRepeatingCharacter {
    public static void main(String[] args) {
        String s="cbad";
        System.out.println("Non repeating Character present in String is: "+nonRepeating(s));
    }

    private static char nonRepeating(String s) {
        int[] characters = new int[26];
        //count frequency
        for(char ch:s.toCharArray()){
            characters[ch-'a']++;
        }
        //check in original order
        for(char ch:s.toCharArray()){
            if(characters[ch-'a'] ==1){
                return ch;
            }
        }
        return '#';
    }
}
