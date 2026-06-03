package com.array.leetcode;
//https://leetcode.com/problems/max-consecutive-ones-iii/description/
public class MaxConsecutiveOneIII {
    public static void main(String[] args) {
        int[] a={1,1,1,0,0,0,1,1,1,1,0};
        int k=2;
        System.out.println("max Consecutive one-> "+maxConsecutiveOne(a,k));
        System.out.println("max Consecutive one-> "+longestOnes(a,k));
        System.out.println("max Consecutive one-> "+longConsecutiveOnes(a,k));
    }

    private static int maxConsecutiveOne(int[] a, int k) {
        int maxlen=0,l=0,r=0,zeros=0;

        while(r<a.length){
            if(a[r] == 0){
                zeros++;
            }
            if(zeros>k){
                if(a[l] == 0){
                    zeros--;
                }
                l++;
            }
            if(zeros<=k){
                maxlen=Math.max(maxlen,r-l+1);
            }
            r++;
        }
        return maxlen;
    }
    public static int longestOnes(int[] nums, int k) {
            int start = 0;
            int end = 0;
            int zeros = 0;

            while (end < nums.length) {
                if (nums[end] == 0) {
                    zeros++;
                }
                end++;
                if (zeros > k) {
                    if (nums[start] == 0) {
                        zeros--;
                    }
                    start++;
                }
            }
            return end - start;
    }
    //brute force approach
    //time-O(n^2)

    public static int longConsecutiveOnes(int[] nums, int k){
        int maxlen=0;

        for(int i=0;i<nums.length;i++){
            int zeroCount=0;
            for(int j=i;j<nums.length;j++){
                if(nums[j]==0 && zeroCount<=k) {
                    zeroCount++;
                }
                if(zeroCount<=k){
                    maxlen=Math.max(maxlen,j-i+1);
                }else{
                    break;
                }
            }
            //Below condition will check if we already for the longest subArray so it will ignore all other combination
            if(maxlen>nums.length-i+1){
                break;
            }
        }
        return maxlen;
    }
}
