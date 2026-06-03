package com.array.leetcode;

public class ValidPalindrome {
    public static void main(String[] args) {
        String s=" ";
        System.out.println(isPalindrome(s));
    }

    private static boolean isPalindrome(String s) {
        s = s.toLowerCase().replaceAll("[^a-z0-9]","");
        int left = 0;
        int right = s.length()-1;

        while(left<=right){
            if(s.charAt(left) == s.charAt(right)){
                left++;
                right--;
            } else {
                return false;
            }
        }
        return true;
    }
}
