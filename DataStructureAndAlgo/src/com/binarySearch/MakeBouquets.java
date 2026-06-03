package com.binarySearch;
//https://leetcode.com/problems/minimum-number-of-days-to-make-m-bouquets/description/
public class MakeBouquets {
    public static void main(String[] args) {
        int[] bloomDay={7,7,7,7,12,7,7};
        int m=2;
        int k=3;
        System.out.println(minDays(bloomDay,m,k));
    }

    private static int minDays(int[] bloomDay, int m, int k) {
        if(((long)m*k)>bloomDay.length)
            return -1;
        int left = Integer.MAX_VALUE;
        int right = Integer.MIN_VALUE;

        for(int day:bloomDay){
            left = Math.min(left,day);
            right = Math.max(right,day);
        }
        while(left < right){
            int mid = left+(right-left)/2;

            if(canMake(bloomDay,m,k,mid)){
                right=mid;
            } else
                left = mid+1;
        }
        return left;
    }

    private static boolean canMake(int[] bloomDay, int m, int k, int day) {
        int count=0;
        int bouquest=0;
        for(int bloom:bloomDay){
            if(bloom<=day){
                count++;
                if(count == k){
                    count=0;
                    bouquest++;
                }
            } else
                count=0;
        }
        return bouquest >= m;
    }
}
