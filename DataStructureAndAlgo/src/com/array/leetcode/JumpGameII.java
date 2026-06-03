package com.array.leetcode;
//https://leetcode.com/problems/jump-game-ii/description/
public class JumpGameII {
    public static void main(String[] args) {
        int[] nums={2,3,1,1,4};
        System.out.println(jump(nums));
    }

    private static int jump(int[] nums) {
        int jump=0;
        int currentEnd=0;
        int fast=0;

        for(int i=0;i<nums.length-1;i++){
            fast= Math.max(fast, i+nums[i]);

            if(i == currentEnd){
                jump++;
                currentEnd=fast;
            }
        }
        return jump;
    }
}
