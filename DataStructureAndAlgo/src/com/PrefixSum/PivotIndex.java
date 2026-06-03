package com.PrefixSum;
//https://leetcode.com/problems/find-pivot-index/description/
public class PivotIndex {
    public static void main(String[] args) {
        int[] nums={1,7,3,6,5,6};
        System.out.println(pivotIndex(nums));
    }

    private static int pivotIndex(int[] nums) {
        int totalSum=0;
        for(int num:nums)
            totalSum+=num;

        int leftsum=0;
        for(int i=0;i<nums.length;i++){
            int rightSum=totalSum-leftsum-nums[i];

            if(leftsum == rightSum){
                return i;
            }
            leftsum+=nums[i];
        }
        return -1;
    }
}
