package com.array.leetcode;
//Leetcode-713
//Given an array of integers nums and an integer k,
//        return the number of contiguous subarrays where the product of all the elements in the subarray is strictly less than k.
public class SubArrayLessThanK {
    public static void main(String[] args) {
        int[] a={10,5,2,6};
        int k=100;

        System.out.println(numSubarrayProductLessThanK(a,k));
    }

    private static int numSubarrayProductLessThanK(int[] a, int k) {
        int l=0,r=0,prod=1,count=0;

        while(r<a.length){
            prod*=a[r];

            while(prod>=k && r>=l){
                if(prod!=0)
                    prod/=a[l];
                l++;
            }
            count+=(r-l+1);
            r++;
        }
        return count;
    }
}
