package com.array.leetcode;

import java.util.Arrays;

/*
LeetCode-2962
You are given an integer array nums and a positive integer k.
Return the number of subarrays where the maximum element of nums appears at least k times in that subArray.
 */
public class countmaxSubArray {
    public static void main(String[] args) {
        int[] a={1,3,2,3,3};
        int k=2;
        System.out.println(countSubarraysV1(a,k));
    }

    private static int countSubarrays(int[] a, int k) {
        int left=0,right=0,count=0,max=0,maxCount=0;
        for(int x:a){
            max=Math.max(max,x);
        }
        while(right<a.length){
            if(a[right] == max){
                maxCount++;
            }
            int i=left;
            int tempcount=maxCount;
            while(tempcount>=k && i<=right){
                if(a[i] == max){
                    tempcount--;
                }
                i++;
            }
            count+=(i-left);
            right++;
        }
        return count;
    }
    //more optimized solution
    private static int countSubarraysV1(int[] a, int k) {
        int left = 0, right =0,ans=0;
        int max=Integer.MIN_VALUE, maxCount=0;
        max =Arrays.stream(a).max().getAsInt();
//        for (int num : a) {
//            max = Math.max(max, num);
//        }

        while(right< a.length || left > right){
            if(a[right] == max) maxCount++;
            while(maxCount>=k){
                if(a[left] == max) maxCount--;
                left++;
                ans+=a.length-right;
            }
            right++;
        }
        return ans;
    }
}
