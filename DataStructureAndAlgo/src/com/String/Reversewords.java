package com.String;
//https://leetcode.com/problems/reverse-words-in-a-string/
import java.util.Arrays;

public class Reversewords {
    public static void main(String[] args) {
        String s="a good   example";
        String str= s.trim().replaceAll("\\s+", " ");
        System.out.println(str);
        StringBuilder reverseString = new StringBuilder();
        String[] resultArray = str.split(" ");
        System.out.println(Arrays.toString(resultArray));
        for(int i=resultArray.length-1;i>=0;i--){
            reverseString.append(resultArray[i]);
            if(i!=0) reverseString.append(" ");
        }
        System.out.println(reverseString);

    }
}
