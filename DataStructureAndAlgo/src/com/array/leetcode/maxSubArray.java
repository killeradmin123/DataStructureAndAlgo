package com.array.leetcode;

//Given an integer array nums, find the
//        subarray
//        with the largest sum, and return its sum.
//        Example 1:
//        Input: nums = [-2,1,-3,4,-1,2,1,-5,4]
//        Output: 6
//        Explanation: The subarray [4,-1,2,1] has the largest sum 6.

public class maxSubArray {
    public static void main(String[] args) {
        int[] a={-2,1,-3,4,-1,2,1,-5,4};
       // System.out.println(maxsubArray(a));
        System.out.println(maxsubArrayV1(a));
    }
    private static int maxsubArray(int[] a) {
        int maxSum=Integer.MIN_VALUE;

        for (int i=0;i<a.length;i++){
            int sum=0;
            for(int j=i;j<a.length;j++){
                sum+=a[j];
                maxSum =Math.max(maxSum,sum);
            }
        }
        return Math.max(0,maxSum);
    }
    public static int maxsubArrayV1(int[] a){
        int maxSum=0;
        int sum=0;
        int start=0,end=0;
        for(int i=0;i<a.length;i++){
            if(sum==0)
                start=i;
            sum += a[i];
            if(sum>maxSum){
                maxSum=sum;
                end=i;
            }
            if(sum<0){
                sum=0;
            }
        }
        System.out.println(start+" "+end);
        for(int i=start;i<=end;i++){
            System.out.print(a[i]+" ");
        }
        System.out.println();
        return Math.max(0,maxSum);
    }
}
