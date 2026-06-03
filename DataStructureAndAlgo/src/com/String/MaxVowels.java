package com.String;

import java.util.PriorityQueue;

public class MaxVowels {
    public static void main(String[] args) {
        String s = "abciiidef";
        int k=3;
        //System.out.println(s.substring(0,3));
        System.out.println(maxVowels(s,k));
    }

    PriorityQueue<Integer> pq=new PriorityQueue<>();

    private static int maxVowels(String s, int k) {
        int start = 0;
        int end = k;
        int max=0;int count = 0;
        while(end<s.length()){

        }
        return max;
    }

    private boolean isVowel(char ch){
        if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
            return true;
        }
        return false;
    }
}
