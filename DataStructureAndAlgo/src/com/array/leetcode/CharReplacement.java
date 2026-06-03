package com.array.leetcode;
//Leetcode->424
//You are given a string s and an integer k. You can choose any character of the string and change it to any other uppercase English character.
// You can perform this operation at most k times.
//Return the length of the longest substring containing the same letter you can get after performing the above operations.
public class CharReplacement {
    public static void main(String[] args) {
        String s="ABAB";
        int k=2;
        System.out.println("maxLength-> "+characterReplacement(s,k));
    }

    private static int characterReplacement(String s, int k) {
        int maxlen=0,r=0,l=0;
        int maxfreq=0; //max freq of char
        int[] hash= new int[26]; //creating a hash array to store the freq of each 26 char
        while(r<s.length()){
            hash[s.charAt(r)-'A']++; //updating the frequency
            maxfreq=Math.max(maxfreq,hash[s.charAt(r)-'A']);//updating the maxfreq

            //check if the substring length-maxfreq exceeds the given k value then have to reduce the substring from left
            if((r-l+1)-maxfreq > k){
                hash[s.charAt(l)-'A']--;
                l++;
            }
            // if it is valid substring update the maxlen value
            if((r-l+1)-'A'<=k){
                maxlen=Math.max(maxlen,r-l+1);
            }
            r++;
        }
        return maxlen;
    }
}
