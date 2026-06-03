package com.array.GeeksForGeeks;

import java.util.HashMap;

//Given an array arr[] containing integers and an integer k,
//        your task is to find the length of the longest subarray where the sum of its elements is equal to the given value k.
//        It is guaranteed that a valid subarray exists.
public class LongestSubArrayWithSum {
    public static void main(String[] args) {
        int[] a={1, -1, 5, -2, 3};
        int k=3;
       // lengthOfLongestSubArray(k,a);
        lengthOfLongestSubArrayV1(k,a);
    }
    //bruteForce
    private static void lengthOfLongestSubArray(int k, int[] a) {
        int len=0;
        int n=a.length;
        for(int i=0;i<n;i++){
            int sum=0;
            for(int j=i;j<n;j++){
                sum+=a[j];
                if(sum == k){
                    len=Math.max(len,j-i+1);
                }
            }
        }
        System.out.println(len);
    }
    //Using Hashing
    private static void lengthOfLongestSubArrayV1(int k, int[] a) {
        int n=a.length;
        HashMap<Integer,Integer> prefixSumMap=new HashMap<>();
        int maxLen=0;
        int sum=0;
        for(int i=0;i<n;i++){
            sum+=a[i];
            if(sum == k){
                maxLen = Math.max(maxLen,i+1);
            }
            int rem=sum-k;
            if(prefixSumMap.containsKey(rem)){
                maxLen= Math.max(maxLen, i-prefixSumMap.get(rem));
            }
            if(!prefixSumMap.containsKey(sum))
                prefixSumMap.put(sum,i);
        }
        System.out.println(maxLen);
    }

}
