package com.array.leetcode;
//https://leetcode.com/problems/trapping-rain-water/
public class TrappingWater {
    public static void main(String[] args) {
        int[] a={0,1,0,2,1,0,1,3,2,1,2,1};
        System.out.println(trap(a));
        System.out.println(trapV1(a));
    }

    //Brute force
    private static int trapV1(int[] a){
        int n=a.length;
        int[] leftMax=new int[n];
        int[] rightMax=new int[n];

        int lWall = 0, rWall = 0;

        for(int i=0;i<n;i++){
            int j=n-i-1;
            leftMax[i] = lWall;
            rightMax[j]= rWall;

            lWall = Math.max(lWall,a[i]);
            rWall = Math.max(rWall,a[j]);
        }
        int sum=0;
        for(int i=0;i<n;i++)
        {
            int pot = Math.min(leftMax[i],rightMax[i]);
            sum+=Math.max(0,pot-a[i]);
        }
        return sum;
    }

    //optimized Solution
    private static int trap(int[] a) {
        int water=0,leftMax=0,rightMax=0;
        int left=0,right = a.length-1;

        while(left < right){
            if(a[left] < a[right]){
                if(a[left] >= leftMax){
                    leftMax=a[left];
                } else {
                    water+=leftMax-a[left];
                }
                left++;
            } else{
                if(a[right]>=rightMax){
                    rightMax = a[right];
                } else {
                    water+=rightMax-a[right];
                }
                right--;
            }
        }
        return water;
    }
}
