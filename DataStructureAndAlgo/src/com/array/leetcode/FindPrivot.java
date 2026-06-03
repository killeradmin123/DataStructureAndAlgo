package com.array.leetcode;

public class FindPrivot {
    public static void main(String[] args) {
        int[] nums={1,7,3,6,5,6};
        System.out.println(pivotPoint(nums));
    }

    private static int pivotPoint(int[] nums) {
        int n=nums.length;
        int[] suffix=new int[nums.length];
        int[] prefix = new int[nums.length];

        // Build prefix sum
        prefix[0]=nums[0];
        for(int i=1;i<nums.length;i++){
            prefix[i] = nums[i] + prefix[i-1];
        }
        // Build suffix sum
        suffix[n - 1] = nums[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            suffix[i] = suffix[i + 1] + nums[i];
        }

        // Find pivot
        for (int i = 0; i < n; i++) {

            int leftSum = (i == 0) ? 0 : prefix[i - 1];
            int rightSum = (i == n - 1) ? 0 : suffix[i + 1];

            if (leftSum == rightSum) {
                return i;
            }
        }
        return -1;
    }
}
