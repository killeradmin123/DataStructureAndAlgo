package com.array.leetcode;
//992. Subarrays with K Different Integers
import java.util.HashMap;

public class SubarrayWithKDistinct {
    public static void main(String[] args) {
        int[] a={1,2,1,2,3};
        int k=2;
        System.out.println(subArraysWithKDistinct(a,k));
    }
    public static int subArraysWithKDistinct(int[] nums, int k) {
        int a=helper(nums,k);
        int b=helper(nums,k-1);
        System.out.println(a+" "+b);
        return helper(nums,k)-helper(nums,k-1);
    }
    public static int helper(int[] nums, int k){
        int c=0,r=0,l=0;
        HashMap<Integer,Integer> map=new HashMap<>();
        while(r<nums.length){
            map.put(nums[r],map.getOrDefault(nums[r],0)+1);

            while(map.size()>k){
                map.put(nums[l],map.get(nums[l])-1);
                if(map.get(nums[l])==0){
                    map.remove(nums[l]);
                }
                l++;
            }
            c=c+(r-l+1);
            r++;
        }
        return c;
    }
}
